package com.springboot.controller;

import com.springboot.model.House;
import com.springboot.model.House.HouseStatus;
import com.springboot.model.User;
import com.springboot.service.HouseImageService;
import com.springboot.service.HouseService;
import com.springboot.service.UserService;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
	 @Autowired
    private  UserService userService;
	 @Autowired
    private  HouseService houseService;
    @Autowired
	private HouseImageService houseImageService;
   

 // ================== Dashboard ==================
    @GetMapping("/dashboard")
    public ModelAndView dashboard(HttpSession session) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return new ModelAndView("redirect:/user/login");
        }
 
        ModelAndView mv = new ModelAndView("adminDashboard");
        mv.addObject("user", admin);
 
        // 1. Metrics
        mv.addObject("totalUsers", userService.count());
        mv.addObject("activeUsers", userService.countActiveUsers());
 
        long totalHouses = houseService.count();
        mv.addObject("totalHouses", totalHouses);
        mv.addObject("pendingPosts", houseService.countByStatus(HouseStatus.PENDING));
        mv.addObject("approvedPosts", houseService.countByStatus(HouseStatus.APPROVED));
 
        // 2. Fetch all house listings for the dashboard table (The fix)
        List<House> allHouses = houseService.findAll();
        mv.addObject("houses", allHouses);
        
        // **********************************************
        // ************** การแก้ไขใหม่ ******************
        // **********************************************
        // 3. Fetch main images map
        mv.addObject("houseImages", houseImageService.getHouseMainImagesMap(allHouses));

 
        return mv;
    }

    // ================== Manage Posts ==================
    @GetMapping("/managePosts")
    public ModelAndView managePosts(HttpSession session,
                                    @RequestParam(value = "status", required = false) HouseStatus status) {

        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return new ModelAndView("redirect:/user/login");
        }

        List<House> posts;
        if (status != null) {
            posts = houseService.findByStatus(status, Pageable.unpaged()).getContent();
        } else {
            posts = houseService.findAll();
        }

        ModelAndView mv = new ModelAndView("adminManagePosts");
        mv.addObject("posts", posts);
        mv.addObject("status", status);
        return mv;
    }

    @GetMapping("/posts/approve/{id}")
    public String approvePost(HttpSession session, @PathVariable Integer id) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return "redirect:/user/login";
        }

        houseService.approveHouse(id);
        return "redirect:/admin/managePosts?status=PENDING";
    }

    @GetMapping("/posts/reject/{id}")
    public String rejectPost(HttpSession session, @PathVariable Integer id) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return "redirect:/user/login";
        }

        houseService.rejectHouse(id, "ไม่ผ่านการตรวจสอบ");
        return "redirect:/admin/managePosts?status=PENDING";
    }

    @GetMapping("/posts/delete/{id}")
    public String deletePost(HttpSession session, @PathVariable Integer id) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return "redirect:/user/login";
        }

        houseService.deleteById(id);
        return "redirect:/admin/managePosts";
    }

    // ================== Manage Users ==================
    @GetMapping("/manageUsers")
    public ModelAndView manageUsers(HttpSession session,
                                    @RequestParam(value = "keyword", required = false) String keyword) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return new ModelAndView("redirect:/user/login");
        }

        List<User> users;
        if (keyword != null && !keyword.trim().isEmpty()) {
            users = userService.searchUsers(keyword.trim());
        } else {
            users = userService.findAll();
        }

        ModelAndView mv = new ModelAndView("manageUsers");
        mv.addObject("users", users);
        return mv;
    }


    //ระงับบัญชี
    @GetMapping("/users/toggleStatus/{id}")
    public String toggleUserStatus(HttpSession session, @PathVariable Integer id) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return "redirect:/user/login";
        }

        userService.toggleUserStatus(id);
        return "redirect:/admin/manageUsers";
    }

    @GetMapping("/users/setAdmin/{id}")
    public String setAdminRole(HttpSession session, @PathVariable Integer id) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return "redirect:/user/login";
        }

        userService.setAdminRole(id);
        return "redirect:/admin/manageUsers";
    }

    @GetMapping("/users/removeAdmin/{id}")
    public String removeAdminRole(HttpSession session, @PathVariable Integer id) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return "redirect:/user/login";
        }

        userService.removeAdminRole(id);
        return "redirect:/admin/manageUsers";
    }

    @GetMapping("/users/resetPassword/{id}")
    public String resetPassword(HttpSession session, @PathVariable Integer id) {
        User admin = (User) session.getAttribute("user");
        if (admin == null || admin.getRole() != User.Role.ADMIN) {
            return "redirect:/user/login";
        }

        userService.setPasswordByAdmin(id, "123456");
        return "redirect:/admin/manageUsers";
    }
 // ================== Admin Login ==================
    @GetMapping("/login")
    public ModelAndView adminLogin(HttpSession session) {
        // ถ้ามี admin อยู่ใน session อยู่แล้ว ให้ redirect ไป dashboard
        User admin = (User) session.getAttribute("user");
        if (admin != null && admin.getRole() == User.Role.ADMIN) {
            return new ModelAndView("redirect:/admin/dashboard");
        }
        
        ModelAndView mv = new ModelAndView("adminLogin");
        return mv;
    }

    @PostMapping("/login")
    public ModelAndView processAdminLogin(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {
        
        ModelAndView mv = new ModelAndView("adminLogin");
        
        try {
            User admin = userService.authenticateAdmin(email, password);
            session.setAttribute("user", admin);
            return new ModelAndView("redirect:/admin/dashboard");
            
        } catch (RuntimeException e) {
            mv.addObject("error", e.getMessage());
            mv.addObject("email", email); // keep email for retry
            return mv;
        }
    }

    @GetMapping("/logout")
    public String adminLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
