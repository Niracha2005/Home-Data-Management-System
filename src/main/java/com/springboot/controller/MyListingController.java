package com.springboot.controller;

import com.springboot.model.Category;
import com.springboot.model.House;
import com.springboot.model.House.HouseStatus;
import com.springboot.model.House.HouseType;
import com.springboot.model.HouseImage;
import com.springboot.model.User;
import com.springboot.service.CategoryService;
import com.springboot.service.HouseImageService;
import com.springboot.service.HouseService;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Controller
public class MyListingController {

	@Autowired
	private HouseService houseService;

	@Autowired
	private HouseImageService houseImageService;
	
	@Autowired
	private CategoryService categoryService;
	
	// ============================= ส่วนลงการประกาศ
		// =====================================
	// ============================= ส่วนลงการประกาศ
		// =====================================
		@Value("${file.upload-dir}")
		private String uploadDir;

		@GetMapping("/create")
		public String createPostPage(Model model) {
			model.addAttribute("provinces", getThaiProvinces());
			 List<Category> categories = categoryService.getAllCategories(); // ดึงข้อมูลหมวดหมู่จากฐานข้อมูล
			    model.addAttribute("categories", categories);
			return "createPost"; // JSP ต้องอยู่ที่ /WEB-INF/views/createPost.jsp
		}

		@PostMapping("/create")
		public String handleUploadAndSaveHouse(
		        @RequestParam("title") String title,
		        @RequestParam("type") String type,
		        @RequestParam("category") Integer categoryId,
		        @RequestParam("price") Double price,
		        @RequestParam("province") String province,
		        @RequestParam("district") String district,
		        @RequestParam("subdistrict") String subdistrict,
		        @RequestParam("postalCode") String postalCode,
		        @RequestParam("address") String address,
		        @RequestParam("bedrooms") Integer bedrooms,
		        @RequestParam("bathrooms") Integer bathrooms,
		        @RequestParam("areaSize") Double areaSize,
		        @RequestParam(value = "parkingSpaces", required = false, defaultValue = "0") Integer parkingSpaces,
		        @RequestParam("description") String description,
		        @RequestParam("mainImage") MultipartFile mainImage, // รูปหลัก
		        @RequestParam("thumbnailImage") MultipartFile thumbnailImage, // รูปรอง
		        @RequestParam(value = "additionalImages", required = false) MultipartFile[] additionalImages, // รูปเพิ่มเติม
		        HttpSession session,
		        RedirectAttributes redirectAttributes) {

		    User currentUser = (User) session.getAttribute("user");
		    if (currentUser == null) {
		        redirectAttributes.addFlashAttribute("error", "กรุณาเข้าสู่ระบบก่อน");
		        return "redirect:/user/login";
		    }

		    try {
		        System.out.println("=== DEBUG: Starting house creation ===");
		        System.out.println("Upload directory: " + uploadDir);
		        
		        Category category = categoryService.findById(categoryId); 
		        if (category == null) {
		            redirectAttributes.addFlashAttribute("error", "ไม่พบหมวดหมู่ที่เลือก");
		            return "redirect:/create";  // หรือสามารถ redirect ไปยังหน้าผิดพลาด
		        }
		        // สร้างบ้าน
		        House house = new House();
		        house.setTitle(title);
		        house.setType("SALE".equalsIgnoreCase(type) ? House.HouseType.SALE : House.HouseType.RENT);
		        house.setPrice(price);
		        house.setProvince(province);
		        house.setDistrict(district);
		        house.setSubDistrict(subdistrict);
		        house.setPostalCode(postalCode);
		        house.setAddress(address);
		        house.setBedrooms(bedrooms);
		        house.setBathrooms(bathrooms);
		        house.setAreaSize(areaSize);
		        house.setParkingSpaces(parkingSpaces != null ? parkingSpaces : 0);
		        house.setDescription(description);
		        house.setUser(currentUser);
		        house.setStatus(House.HouseStatus.PENDING);
		        house.setCreatedAt(LocalDateTime.now());

		        House savedHouse = houseService.save(house);
		        System.out.println("House saved with ID: " + savedHouse.getId());

		        // สร้างโฟลเดอร์อัปโหลด
		        Path uploadPath = Paths.get(uploadDir);
		        if (!Files.exists(uploadPath)) {
		            Files.createDirectories(uploadPath);
		        }

		        // อัปโหลดรูปภาพหลัก
		        if (mainImage != null && !mainImage.isEmpty()) {
		            System.out.println("Uploading main image: " + mainImage.getOriginalFilename());
		            String mainFilename = uploadImage(mainImage, uploadPath);
		            
		            HouseImage mainHouseImage = new HouseImage();
		            mainHouseImage.setHouse(savedHouse);
		            mainHouseImage.setFileName(mainFilename);
		            mainHouseImage.setFilePath("/uploads/" + mainFilename);
		            mainHouseImage.setImageType("MAIN");
		            mainHouseImage.setIsMain(true);
		            houseImageService.save(mainHouseImage);
		            System.out.println("Main image saved");
		        }

		        // อัปโหลดรูปภาพรอง (Thumbnail)
		        if (thumbnailImage != null && !thumbnailImage.isEmpty()) {
		            System.out.println("Uploading thumbnail image: " + thumbnailImage.getOriginalFilename());
		            String thumbnailFilename = uploadImage(thumbnailImage, uploadPath);
		            
		            HouseImage thumbnailHouseImage = new HouseImage();
		            thumbnailHouseImage.setHouse(savedHouse);
		            thumbnailHouseImage.setFileName(thumbnailFilename);
		            thumbnailHouseImage.setFilePath("/uploads/" + thumbnailFilename);
		            thumbnailHouseImage.setImageType("THUMBNAIL");
		            thumbnailHouseImage.setIsMain(false);
		            houseImageService.save(thumbnailHouseImage);
		            System.out.println("Thumbnail image saved");
		        }

		        

		        redirectAttributes.addFlashAttribute("message", 
		            "สร้างประกาศเรียบร้อย! รอแอดมินอนุมัติ - อัปโหลดรูปภาพสำเร็จ");
		        return "redirect:/my-listings";

		    } catch (Exception e) {
		        System.err.println("=== ERROR in house creation ===");
		        e.printStackTrace();
		        redirectAttributes.addFlashAttribute("error", 
		            "เกิดข้อผิดพลาดในการอัปโหลดรูป: " + e.getMessage());
		        return "redirect:/create";
		    }
		}

		// Helper method สำหรับอัปโหลดรูปภาพ
		private String uploadImage(MultipartFile image, Path uploadPath) throws IOException {
		    String filename = UUID.randomUUID() + "_" + 
		        image.getOriginalFilename().replace(" ", "_");
		    Path dest = uploadPath.resolve(filename);
		    Files.copy(image.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);
		    return filename;
		}
		
		@PostConstruct
		public void checkUploadDirectory() {
		    try {
		        Path uploadPath = Paths.get(uploadDir);
		        System.out.println("=== Checking Upload Directory ===");
		        System.out.println("Upload dir from properties: " + uploadDir);
		        System.out.println("Absolute path: " + uploadPath.toAbsolutePath());
		        System.out.println("Exists: " + Files.exists(uploadPath));
		        System.out.println("Is directory: " + Files.isDirectory(uploadPath));
		        System.out.println("Is writable: " + Files.isWritable(uploadPath));
		        
		        if (!Files.exists(uploadPath)) {
		            Files.createDirectories(uploadPath);
		            System.out.println("Created upload directory");
		        }
		        System.out.println("=================================");
		    } catch (Exception e) {
		        System.err.println("Error checking upload directory: " + e.getMessage());
		    }
		}

		/**
		 * สร้าง Map สำหรับรูปภาพของบ้าน (ทั้งหลักและย่อย)
		 */
		private Map<Integer, Map<String, Object>> createHouseImagesDetailMap(List<House> houses) {
			Map<Integer, Map<String, Object>> houseImagesMap = new HashMap<>();

			for (House house : houses) {
				Map<String, Object> imageInfo = new HashMap<>();
				List<HouseImage> images = houseImageService.findByHouseId(house.getId());

				String mainImagePath = "/images/default-house.jpg";
				List<String> subImagePaths = new ArrayList<>();

				for (HouseImage img : images) {
					// แก้ไข path ให้ถูกต้อง - ใช้ fileName แทน filePath
					String path = "/uploads/" + img.getFileName();

					if (img.getIsMain()) {
						mainImagePath = path;
					} else {
						subImagePaths.add(path);
					}
				}

				imageInfo.put("mainImage", mainImagePath);
				imageInfo.put("subImages", subImagePaths);
				imageInfo.put("totalImages", images.size());

				houseImagesMap.put(house.getId(), imageInfo);
			}

			return houseImagesMap;
		}
		
		// helper method
		private List<String> getThaiProvinces() {
			return List.of("กรุงเทพมหานคร", "กระบี่", "กาญจนบุรี", "กาฬสินธุ์", "กำแพงเพชร", "ขอนแก่น", "จันทบุรี",
					"ฉะเชิงเทรา", "ชลบุรี", "ชัยนาท", "ชัยภูมิ", "ชุมพร", "เชียงราย", "เชียงใหม่", "ตรัง", "ตราด", "ตาก",
					"นครนายก", "นครปฐม", "นครพนม", "นครราชสีมา", "นครศรีธรรมราช", "นครสวรรค์", "นนทบุรี", "นราธิวาส",
					"น่าน", "บึงกาฬ", "บุรีรัมย์", "ปทุมธานี", "ประจวบคีรีขันธ์", "ปราจีนบุรี", "ปัตตานี",
					"พระนครศรีอยุธยา", "พังงา", "พัทลุง", "พิจิตร", "พิษณุโลก", "เพชรบุรี", "เพชรบูรณ์", "แพร่", "ภูเก็ต",
					"มหาสารคาม", "มุกดาหาร", "แม่ฮ่องสอน", "ยโสธร", "ยะลา", "ร้อยเอ็ด", "ระนอง", "ระยอง", "ราชบุรี",
					"ลพบุรี", "ลำปาง", "ลำพูน", "เลย", "ศรีสะเกษ", "สกลนคร", "สงขลา", "สตูล", "สมุทรปราการ", "สมุทรสงคราม",
					"สมุทรสาคร", "สระแก้ว", "สระบุรี", "สิงห์บุรี", "สุโขทัย", "สุพรรณบุรี", "สุราษฎร์ธานี", "สุรินทร์",
					"หนองคาย", "หนองบัวลำภู", "อ่างทอง", "อำนาจเจริญ", "อุดรธานี", "อุตรดิตถ์", "อุทัยธานี", "อุบลราชธานี");
		}


	/** ================= หน้าจัดการประกาศของฉัน ================== */
	@GetMapping("/my-listings")
	public ModelAndView myListings(HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			return new ModelAndView("redirect:/user/login");
		}

		List<House> myHouses = houseService.findByUser(user);

		System.out.println("=== DEBUG: My Listings ===");
		System.out.println("Found " + myHouses.size() + " houses for user: " + user.getName());

		for (House house : myHouses) {
			List<HouseImage> images = houseImageService.findByHouseId(house.getId());
			System.out.println("House ID: " + house.getId() + ", Title: " + house.getTitle() + ", Images: "
					+ images.size());

			for (HouseImage img : images) {
				System.out.println("  - Image: " + img.getFileName() + ", isMain: " + img.getIsMain() + ", Path: "
						+ img.getFilePath());
			}
		}

		ModelAndView mv = new ModelAndView("myListings");
		mv.addObject("houses", myHouses);
		mv.addObject("houseImagesDetail", createHouseImagesMap(myHouses));

		return mv;
	}

	/** ================= ลบประกาศ ================== */
	@PostMapping("/house/delete/{id}")
	public String deleteHouse(@PathVariable int id, HttpSession session, RedirectAttributes redirectAttributes) {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			redirectAttributes.addFlashAttribute("error", "กรุณาเข้าสู่ระบบก่อน");
			return "redirect:/user/login";
		}

		try {
			Optional<House> optionalHouse = houseService.findById(id);

			if (optionalHouse.isPresent()) {
				House house = optionalHouse.get();

				// ตรวจสอบว่าผู้ใช้เป็นเจ้าของบ้านหรือไม่
				if (house.getUser().getId() == user.getId()) {
					// ลบบ้าน (cascade จะลบรูปภาพและข้อมูลที่เกี่ยวข้องอัตโนมัติ)
					houseService.deleteById(id);

					redirectAttributes.addFlashAttribute("success",
							"ลบประกาศ '" + house.getTitle() + "' เรียบร้อยแล้ว");
				} else {
					redirectAttributes.addFlashAttribute("error", "คุณไม่มีสิทธิ์ลบประกาศนี้");
				}
			} else {
				redirectAttributes.addFlashAttribute("error", "ไม่พบประกาศที่ต้องการลบ");
			}

		} catch (Exception e) {
			System.err.println("Error deleting house: " + e.getMessage());
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("error", "เกิดข้อผิดพลาดในการลบประกาศ กรุณาลองใหม่อีกครั้ง");
		}

		return "redirect:/my-listings";
	}

	/** ================= ยืนยันการลบประกาศ ================== */
	@GetMapping("/house/confirm-delete/{id}")
	public ModelAndView confirmDelete(@PathVariable int id, HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			return new ModelAndView("redirect:/user/login");
		}

		Optional<House> optionalHouse = houseService.findById(id);
		if (!optionalHouse.isPresent() || optionalHouse.get().getUser().getId() != user.getId()) {
			ModelAndView mv = new ModelAndView("redirect:/my-listings");
			return mv;
		}

		ModelAndView mv = new ModelAndView("confirmDelete");
		mv.addObject("house", optionalHouse.get());
		return mv;
	}

	/** ================= เปลี่ยนสถานะประกาศ ================== */
	@PostMapping("/house/update-status/{id}")
	public String updateHouseStatus(@PathVariable int id, @RequestParam String status, HttpSession session,
			RedirectAttributes redirectAttributes) {

		User user = (User) session.getAttribute("user");
		if (user == null) {
			redirectAttributes.addFlashAttribute("error", "กรุณาเข้าสู่ระบบก่อน");
			return "redirect:/user/login";
		}

		try {
			Optional<House> optionalHouse = houseService.findById(id);

			if (optionalHouse.isPresent()) {
				House house = optionalHouse.get();

				// ตรวจสอบว่าผู้ใช้เป็นเจ้าของบ้านหรือไม่
				if (house.getUser().getId() != user.getId()) {
					redirectAttributes.addFlashAttribute("error", "คุณไม่มีสิทธิ์ในการจัดการประกาศนี้");
					return "redirect:/my-listings";
				}

				// ตรวจสอบว่าสถานะปัจจุบันเป็น APPROVED เท่านั้น
				if (house.getStatus() != HouseStatus.APPROVED) {
					redirectAttributes.addFlashAttribute("error", "สามารถเปลี่ยนสถานะได้เฉพาะประกาศที่อนุมัติแล้ว");
					return "redirect:/my-listings";
				}

				// ตรวจสอบว่าสถานะที่ต้องการเปลี่ยนเป็นถูกต้องหรือไม่
				HouseStatus newStatus;
				String statusMessage = "";

				if ("RENTED".equalsIgnoreCase(status)) {
					if (house.getType() != House.HouseType.RENT) {
						redirectAttributes.addFlashAttribute("error", "ประเภทบ้านไม่ตรงกับสถานะที่ต้องการ");
						return "redirect:/my-listings";
					}
					newStatus = HouseStatus.RENTED;
					statusMessage = "เช่าแล้ว";
				} else if ("SOLD".equalsIgnoreCase(status)) {
					if (house.getType() != House.HouseType.SALE) {
						redirectAttributes.addFlashAttribute("error", "ประเภทบ้านไม่ตรงกับสถานะที่ต้องการ");
						return "redirect:/my-listings";
					}
					newStatus = HouseStatus.SOLD;
					statusMessage = "ขายแล้ว";
				} else if ("APPROVED".equalsIgnoreCase(status)) {
					newStatus = HouseStatus.APPROVED;
					statusMessage = "อนุมัติแล้ว";
				} else {
					redirectAttributes.addFlashAttribute("error", "สถานะไม่ถูกต้อง");
					return "redirect:/my-listings";
				}

				// อัปเดตสถานะ
				house.setStatus(newStatus);
				houseService.save(house);

				redirectAttributes.addFlashAttribute("success",
						"เปลี่ยนสถานะ '" + house.getTitle() + "' เป็น " + statusMessage + " เรียบร้อยแล้ว");

			} else {
				redirectAttributes.addFlashAttribute("error", "ไม่พบประกาศที่ต้องการ");
			}

		} catch (Exception e) {
			System.err.println("Error updating house status: " + e.getMessage());
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("error", "เกิดข้อผิดพลาดในการเปลี่ยนสถานะ กรุณาลองใหม่อีกครั้ง");
		}

		return "redirect:/my-listings";
	}

	/** ================= Debug: แสดงข้อมูลรูปภาพ ================== */
	@GetMapping("/debug/images/{houseId}")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> debugImages(@PathVariable Integer houseId) {
		Map<String, Object> debug = new HashMap<>();

		List<HouseImage> images = houseImageService.findByHouseId(houseId);
		debug.put("houseId", houseId);
		debug.put("imageCount", images.size());
		debug.put("uploadDir", uploadDir);

		List<Map<String, Object>> imageDetails = new ArrayList<>();
		for (HouseImage img : images) {
			Map<String, Object> imgDetail = new HashMap<>();
			imgDetail.put("fileName", img.getFileName());
			imgDetail.put("filePath", img.getFilePath());
			imgDetail.put("isMain", img.getIsMain());

			// ตรวจสอบว่าไฟล์มีอยู่จริงหรือไม่
			Path fullPath = Paths.get(uploadDir, img.getFileName());
			imgDetail.put("fileExists", Files.exists(fullPath));
			imgDetail.put("fullPath", fullPath.toString());

			imageDetails.add(imgDetail);
		}
		debug.put("images", imageDetails);

		return ResponseEntity.ok(debug);
	}

	/** ================= Debug: ข้อมูลประกาศของฉัน ================== */
	@GetMapping("/debug/my-listings")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> debugMyListings(HttpSession session) {
		User user = (User) session.getAttribute("user");
		if (user == null) {
			return ResponseEntity.badRequest().body(Map.of("error", "Not logged in"));
		}

		List<House> myHouses = houseService.findByUser(user);
		Map<String, Object> debugInfo = new HashMap<>();

		List<Map<String, Object>> housesDebug = new ArrayList<>();
		for (House house : myHouses) {
			Map<String, Object> houseDebug = new HashMap<>();
			houseDebug.put("id", house.getId());
			houseDebug.put("title", house.getTitle());

			// ใช้ createHouseImagesMap
			String imagePathFromMap = createHouseImagesMap(List.of(house)).get(house.getId());
			houseDebug.put("imagePathFromMap", imagePathFromMap);

			// ใช้ houseImageService
			String imagePathFromService = houseImageService.getHouseMainImagesMap(List.of(house)).get(house.getId());
			houseDebug.put("imagePathFromService", imagePathFromService);

			// ข้อมูลรูปภาพทั้งหมด
			List<HouseImage> images = houseImageService.findByHouseId(house.getId());
			houseDebug.put("imageCount", images.size());

			List<Map<String, Object>> imageDetails = new ArrayList<>();
			for (HouseImage img : images) {
				Map<String, Object> imgDetail = new HashMap<>();
				imgDetail.put("fileName", img.getFileName());
				imgDetail.put("filePath", img.getFilePath());
				imgDetail.put("isMain", img.getIsMain());

				// ตรวจสอบว่าไฟล์มีอยู่จริงหรือไม่
				Path fullPath = Paths.get(uploadDir, img.getFileName());
				imgDetail.put("fileExists", Files.exists(fullPath));

				imageDetails.add(imgDetail);
			}
			houseDebug.put("images", imageDetails);

			housesDebug.add(houseDebug);
		}

		debugInfo.put("user", user.getName());
		debugInfo.put("totalHouses", myHouses.size());
		debugInfo.put("houses", housesDebug);
		debugInfo.put("uploadDir", uploadDir);

		return ResponseEntity.ok(debugInfo);
	}

	/** ================= Helper Methods ================== */
	private Map<Integer, String> createHouseImagesMap(List<House> houses) {
		Map<Integer, String> houseImages = new HashMap<>();
		for (House house : houses) {
			String path = houseImageService.findMainImageByHouseId(house.getId()).map(HouseImage::getFilePath)
					.orElse("/images/default-house.jpg");
			houseImages.put(house.getId(), path);
		}
		return houseImages;
	}
}