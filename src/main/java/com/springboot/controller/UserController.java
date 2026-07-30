package com.springboot.controller;

import com.springboot.model.ContactMessage;
import com.springboot.model.House;
import com.springboot.model.User;
import com.springboot.repository.HouseRepository;
import com.springboot.service.ContactMessageService;
import com.springboot.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.*;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private HouseRepository houseRepository;

	@Autowired
	private ContactMessageService contactMessageService;

	// ================= Login =================
	@GetMapping("/login")
	public ModelAndView loginPage() {
		return new ModelAndView("login");
	}

	@PostMapping("/loginuser")
	public ModelAndView loginUser(@RequestParam String usernameOrEmail, @RequestParam String password,
			@RequestParam(required = false) String redirectUrl, HttpSession session,
			RedirectAttributes redirectAttributes) {
		ModelAndView mv = new ModelAndView();

		try {
			User user = userService.authenticateUser(usernameOrEmail, password);

			if (user == null) {
				mv.setViewName("login");
				mv.addObject("error", "ชื่อผู้ใช้หรือรหัสผ่านไม่ถูกต้อง");
				if (redirectUrl != null && !redirectUrl.isEmpty()) {
					mv.addObject("redirectUrl", redirectUrl);
				}
				return mv;
			}

			// ✅ Login สำเร็จ
			session.setAttribute("user", user);

			if (user.getRole() == User.Role.ADMIN) {
				mv.setViewName("redirect:/admin/dashboard");
			} else {
				if (redirectUrl != null && !redirectUrl.isEmpty()) {
					mv.setViewName("redirect:" + redirectUrl);
				} else {
					mv.setViewName("redirect:/home");
				}
			}

		} catch (RuntimeException e) {
			// จับ Exception กรณีบัญชีถูกระงับ
			if ("ACCOUNT_SUSPENDED".equals(e.getMessage())) {
				mv.setViewName("login");
				mv.addObject("error", "❌ บัญชีของคุณถูกระงับ กรุณาติดต่อผู้ดูแลระบบ");
			} else {
				mv.setViewName("login");
				mv.addObject("error", "เกิดข้อผิดพลาด: " + e.getMessage());
			}
		}

		return mv;
	}

	// ================= Register =================
	@GetMapping("/register")
	public ModelAndView registerPage() {
		return new ModelAndView("register");
	}

	@PostMapping("/register")
	public ModelAndView registerUser(@RequestParam String name, @RequestParam String email,
			@RequestParam String password, @RequestParam(required = false) String firstName,
			@RequestParam(required = false) String lastName, @RequestParam(required = false) String phoneNumber) {
		ModelAndView mv = new ModelAndView();

		try {
			if (userService.existsByEmail(email)) {
				mv.setViewName("register");
				mv.addObject("error", "อีเมลนี้ถูกใช้แล้ว กรุณาใช้อีเมลอื่น");
				return mv;
			}

			if (userService.existsByName(name)) {
				mv.setViewName("register");
				mv.addObject("error", "ชื่อผู้ใช้นี้ถูกใช้แล้ว กรุณาใช้ชื่อผู้ใช้อื่น");
				return mv;
			}

			User newUser = userService.createUser(name, email, password, firstName, lastName, phoneNumber);

			if (newUser != null) {
				mv.setViewName("redirect:/user/login");
				mv.addObject("success", "ลงทะเบียนสำเร็จ กรุณาเข้าสู่ระบบ");
			} else {
				mv.setViewName("register");
				mv.addObject("error", "เกิดข้อผิดพลาดในการลงทะเบียน");
			}
		} catch (Exception e) {
			mv.setViewName("register");
			mv.addObject("error", "เกิดข้อผิดพลาดในการลงทะเบียน: " + e.getMessage());
		}

		return mv;
	}

	// ================= Houses =================
	@GetMapping("/houses")
	public String userHouses(HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			return "redirect:/user/login";
		}
		return "redirect:/listhouses";
	}

	// ================= Logout =================
	@GetMapping("/logout")
	public ModelAndView logout(HttpSession session) {
		session.invalidate();
		ModelAndView mv = new ModelAndView("redirect:/home");
		mv.addObject("success", "ออกจากระบบเรียบร้อย");
		return mv;
	}

	// ================= Profile =================
	@GetMapping("/profile")
	public ModelAndView userProfile(HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			return new ModelAndView("redirect:/user/login");
		}

		// ดึงข้อความที่ส่งถึง user คนนี้ (recipient_id)
		List<ContactMessage> messages = contactMessageService.findByRecipientId(user.getId());

		return new ModelAndView("profile").addObject("user", user).addObject("messages", messages);
	}

	@PostMapping("/api/profile/update")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> updateProfile(@RequestParam String firstName,
			@RequestParam String lastName, @RequestParam String phoneNumber, HttpSession session) {
		Map<String, Object> response = new HashMap<>();
		User user = (User) session.getAttribute("user");

		if (user == null) {
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบ");
			return ResponseEntity.ok(response);
		}

		try {
			User updatedUser = userService.updateProfile(user.getId(), firstName, lastName, phoneNumber);
			session.setAttribute("user", updatedUser);

			Map<String, Object> userData = new HashMap<>();
			userData.put("id", updatedUser.getId());
			userData.put("name", updatedUser.getName());
			userData.put("email", updatedUser.getEmail());
			userData.put("firstName", updatedUser.getFirstName());
			userData.put("lastName", updatedUser.getLastName());
			userData.put("phoneNumber", updatedUser.getPhoneNumber());
			userData.put("role", updatedUser.getRole());

			response.put("success", true);
			response.put("message", "อัปเดตข้อมูลเรียบร้อย");
			response.put("user", userData);
		} catch (Exception e) {
			response.put("success", false);
			response.put("message", "เกิดข้อผิดพลาดในการอัปเดตข้อมูล: " + e.getMessage());
		}
		return ResponseEntity.ok(response);
	}
	
	 // ================= Change Password =================
    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@RequestBody Map<String, String> payload,
                                            HttpSession session) {
        String currentPassword = payload.get("currentPassword");
        String newPassword = payload.get("newPassword");
        String confirmPassword = payload.get("confirmPassword");

        Map<String, Object> response = new HashMap<>();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.put("success", false);
            response.put("message", "กรุณาเข้าสู่ระบบก่อน");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        try {
            User updatedUser = userService.changePassword(user.getId(), currentPassword, newPassword);
            session.setAttribute("user", updatedUser);
            response.put("success", true);
            response.put("message", "เปลี่ยนรหัสผ่านสำเร็จ");
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
        }

        return ResponseEntity.ok(response);
    }


	// ================= Messages =================
	@PostMapping("/api/messages/{messageId}/read")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> markMessageAsRead(@PathVariable Integer messageId, HttpSession session) {

		System.out.println("===== START markMessageAsRead =====");
		System.out.println("messageId: " + messageId);

		Map<String, Object> response = new HashMap<>();
		User user = (User) session.getAttribute("user");

		System.out.println("user from session: " + (user != null ? user.getId() : "null"));

		if (user == null) {
			System.out.println("User is null - redirecting to login");
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบ");
			return ResponseEntity.ok(response);
		}

		try {
			System.out.println("Calling markAsRead service...");
			boolean success = contactMessageService.markAsRead(messageId, user.getId());
			System.out.println("Service returned: " + success);

			if (success) {
				response.put("success", true);
				response.put("message", "ทำเป็นอ่านแล้ว");
			} else {
				response.put("success", false);
				response.put("message", "ไม่พบข้อความ");
			}
		} catch (RuntimeException e) {
			System.out.println("RuntimeException: " + e.getMessage());
			e.printStackTrace();
			response.put("success", false);
			response.put("message", e.getMessage());
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
			e.printStackTrace();
			response.put("success", false);
			response.put("message", "เกิดข้อผิดพลาด: " + e.getMessage());
		}

		System.out.println("Response: " + response);
		System.out.println("===== END markMessageAsRead =====");
		return ResponseEntity.ok(response);
	}

	@GetMapping("/api/messages/unread-count")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getUnreadCount(HttpSession session) {
		Map<String, Object> response = new HashMap<>();
		User user = (User) session.getAttribute("user");

		if (user == null) {
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบ");
			return ResponseEntity.ok(response);
		}

		long unreadCount = contactMessageService.countUnreadMessagesByRecipient(user);
		response.put("success", true);
		response.put("count", unreadCount);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/api/messages/mark-all-read")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> markAllMessagesAsRead(HttpSession session) {
		Map<String, Object> response = new HashMap<>();
		User user = (User) session.getAttribute("user");

		if (user == null) {
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบ");
			return ResponseEntity.ok(response);
		}

		contactMessageService.markMessageAsRead(user);
		response.put("success", true);
		response.put("message", "อ่านข้อความทั้งหมดเรียบร้อย");
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/api/messages/{messageId}/delete")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> deleteMessage(@PathVariable Integer messageId, HttpSession session) {
		Map<String, Object> response = new HashMap<>();
		User user = (User) session.getAttribute("user");

		if (user == null) {
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบ");
			return ResponseEntity.ok(response);
		}

		contactMessageService.deleteMessage(messageId, user);
		response.put("success", true);
		response.put("message", "ลบข้อความเรียบร้อย");
		return ResponseEntity.ok(response);
	}

	@GetMapping("/api/messages")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> getUserMessages(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, HttpSession session) {
		Map<String, Object> response = new HashMap<>();
		User user = (User) session.getAttribute("user");

		if (user == null) {
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบ");
			return ResponseEntity.ok(response);
		}

		var messagesPage = contactMessageService.getMessagesByRecipient(user, PageRequest.of(page, size));

		List<Map<String, Object>> formattedMessages = new ArrayList<>();
		for (ContactMessage msg : messagesPage.getContent()) {
			Map<String, Object> msgMap = new HashMap<>();
			msgMap.put("id", msg.getId());
			msgMap.put("senderName", msg.getSenderName());
			msgMap.put("senderEmail", msg.getSenderEmail());
			msgMap.put("senderPhone", msg.getSenderPhone());
			msgMap.put("content", msg.getContent());
			msgMap.put("isRead", msg.getIsRead());

			if (msg.getCreatedAt() != null) {
				msgMap.put("createdAt", msg.getCreatedAt().toString());
				msgMap.put("formattedDate",
						msg.getCreatedAt().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
			}
			if (msg.getHouse() != null) {
				msgMap.put("houseId", msg.getHouse().getId());
				msgMap.put("houseName", msg.getHouse().getTitle());
			}

			formattedMessages.add(msgMap);
		}

		response.put("success", true);
		response.put("messages", formattedMessages);
		response.put("currentPage", page);
		response.put("totalPages", messagesPage.getTotalPages());
		response.put("totalMessages", messagesPage.getTotalElements());
		return ResponseEntity.ok(response);
	}

	// ================= Contact Owner =================
	@PostMapping("/api/contact")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> sendContactMessage(@RequestParam Integer houseId,
			@RequestParam String contactName, @RequestParam String contactEmail, @RequestParam String contactPhone,
			@RequestParam String message, HttpSession session) {
		Map<String, Object> response = new HashMap<>();
		User sender = (User) session.getAttribute("user");

		if (sender == null) {
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบ");
			return ResponseEntity.ok(response);
		}

		try {
			House house = houseRepository.findById(houseId).orElseThrow(() -> new RuntimeException("ไม่พบบ้าน"));

			User recipient = house.getUser();
			if (recipient == null) {
				throw new RuntimeException("บ้านนี้ไม่มีเจ้าของที่ระบุ");
			}

			ContactMessage msg = contactMessageService.sendMessage(contactName, contactEmail, contactPhone, message,
					house, recipient);

			response.put("success", true);
			response.put("message", "ส่งข้อความเรียบร้อย");
		} catch (Exception e) {
			response.put("success", false);
			response.put("message", "เกิดข้อผิดพลาด: " + e.getMessage());
		}
		return ResponseEntity.ok(response);
	}
}