package com.springboot.controller;

import com.springboot.model.House;
import com.springboot.model.HouseImage;
import com.springboot.model.User;
import com.springboot.service.CategoryService;
import com.springboot.service.FavoriteService;
import com.springboot.service.HouseImageService;
import com.springboot.service.HouseService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class HouseController {

	@Autowired
	private HouseService houseService;

	@Autowired
	private HouseImageService houseImageService;

	@Autowired
	private CategoryService categoryService;

	@Autowired
	private FavoriteService favoriteService;


	/** ================= หน้า Home ================== */
	@GetMapping({ "/", "/home" })
	public ModelAndView homePage(
	        @RequestParam(required = false) String type,
	        @RequestParam(required = false) Integer categoryId,
	        @RequestParam(required = false) String province,
	        HttpSession session) {

	    ModelAndView mav = new ModelAndView("home");


	    House.HouseType houseType = null;
	    if ("SALE".equalsIgnoreCase(type)) houseType = House.HouseType.SALE;
	    if ("RENT".equalsIgnoreCase(type)) houseType = House.HouseType.RENT;

	    mav.addObject("categories", categoryService.getAllCategories());
	    mav.addObject("provinces", getThaiProvinces());
	    mav.addObject("selectedType", type);
	    mav.addObject("selectedCategoryId", categoryId);
	    mav.addObject("selectedProvince", province);

	    boolean isSearch = (type != null && !type.isEmpty())
	            || (categoryId != null)
	            || (province != null && !province.isEmpty());

	    if (isSearch) {
	       
	        List<House> searchResults = houseService.findHousesWithFilters(
	                House.HouseStatus.APPROVED,
	                houseType,
	                province,
	                null,       // district
	                null,       // minPrice
	                null,       // maxPrice
	                null,       // minBedrooms
	                null,       // maxBedrooms
	                null,       // minArea
	                null,       // maxArea
	                categoryId,
	                PageRequest.of(0, 20)
	        ).getContent();

	        mav.addObject("searchResults", searchResults);
	        mav.addObject("houseImages", createHouseImagesMap(searchResults));
	    }

	    // บ้านล่าสุด
	    List<House> latestHouses = houseService.findLatestHouses(
	            House.HouseStatus.APPROVED, PageRequest.of(0, 4)
	    ).getContent();
	    mav.addObject("latestHouses", latestHouses);
	    mav.addObject("latestHouseImages", createHouseImagesMap(latestHouses));

	    // บ้านแนะนำ
	    List<House> featuredHouses = houseService.findFeaturedHouses(
	            House.HouseStatus.APPROVED, PageRequest.of(0, 6)
	    ).getContent();
	    mav.addObject("featuredHouses", featuredHouses);
	    mav.addObject("featuredHouseImages", createHouseImagesMap(featuredHouses));

	    return mav;
	}



	/** ================= หน้าแสดงบ้านทั้งหมด ================== */
	@GetMapping("/listhouses")
	public ModelAndView listHouses(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(required = false) String type,
	        @RequestParam(required = false) Integer categoryId,
	        @RequestParam(required = false) String province,
	        HttpSession session) {

	    //ตรวจสอบการล็อกอิน
	    User currentUser = (User) session.getAttribute("user");
	    if (currentUser == null) {
	        return new ModelAndView("redirect:/user/login");
	    }

	    ModelAndView mav = new ModelAndView("listHouses");

	    // ประเภทบ้าน (ขาย / เช่า)
	    House.HouseType houseType = null;
	    if ("SALE".equalsIgnoreCase(type)) {
	        houseType = House.HouseType.SALE;
	    } else if ("RENT".equalsIgnoreCase(type)) {
	        houseType = House.HouseType.RENT;
	    }

	    // Query ข้อมูลบ้านตามเงื่อนไข
	    var pageRequest = PageRequest.of(page, size);
	    var housesPage = houseService.findHousesWithFilters(
	            House.HouseStatus.APPROVED, houseType, province,
	            null, null, null, null, null, null, null,
	            categoryId, pageRequest);

	    // เพิ่มข้อมูลบ้านและภาพ
	    List<House> houses = housesPage.getContent();
	    mav.addObject("houses", houses);
	    mav.addObject("houseImages", createHouseImagesMap(houses));

	    //  Pagination
	    mav.addObject("currentPage", page);
	    mav.addObject("totalPages", housesPage.getTotalPages());
	    mav.addObject("totalHouses", housesPage.getTotalElements());

	    //  categories & provinces
	    mav.addObject("categories", categoryService.getAllCategories());
	    mav.addObject("provinces", getThaiProvinces());

	    // ส่งค่าที่เลือกไว้กลับไป JSP (เพื่อให้ select box คงค่าที่เลือก)
	    mav.addObject("selectedType", type);
	    mav.addObject("selectedCategoryId", categoryId);
	    mav.addObject("selectedProvince", province);

	    return mav;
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

	/** ================= Helper method ================== */
	private Map<Integer, String> createHouseImagesMap(List<House> houses) {
		Map<Integer, String> houseImages = new HashMap<>();
		for (House house : houses) {
			String path = houseImageService.findMainImageByHouseId(house.getId()).map(HouseImage::getFilePath)
					.orElse("/images/default-house.jpg");
			houseImages.put(house.getId(), path);
		}
		return houseImages;
	}

	/** ================= หน้ารายละเอียดบ้าน ================== */
	@GetMapping("/house/detail/{id}")
	public ModelAndView houseDetail(@PathVariable Integer id, HttpSession session, RedirectAttributes redirectAttributes) {
		//  ตรวจสอบว่าผู้ใช้ล็อกอินหรือไม่
		User currentUser = (User) session.getAttribute("user");
	    if (currentUser == null) {
	        return new ModelAndView("redirect:/user/login");
	    }

		ModelAndView mav = new ModelAndView("houseDetail");

		Optional<House> houseOpt = houseService.findById(id);
		if (!houseOpt.isPresent()) {
			mav.setViewName("error/404");
			return mav;
		}

		House house = houseOpt.get();
		houseService.incrementViewCount(id);

		// โหลดข้อมูลเจ้าของบ้าน
		User owner = house.getUser();
		owner.getName();
		owner.getPhoneNumber();
		owner.getEmail();

		List<HouseImage> houseImages = houseImageService.findByHouseId(id);

		boolean isFavorite = favoriteService.isFavorite(currentUser.getId(), id);
		long favoriteCount = favoriteService.countHouseFavorites(id);

		// แปลง LocalDateTime เป็น Date สำหรับ JSP
		java.util.Date createdAtDate = null;
		if (house.getCreatedAt() != null) {
			createdAtDate = java.util.Date
					.from(house.getCreatedAt().atZone(java.time.ZoneId.systemDefault()).toInstant());
		}

		List<House> similarHouses = new ArrayList<>(
				houseService.findHousesWithFilters(House.HouseStatus.APPROVED, house.getType(), house.getProvince(),
						null, null, null, null, null, null, null, null, PageRequest.of(0, 4)).getContent());
		similarHouses.removeIf(h -> h.getId() == house.getId());

		mav.addObject("house", house);
		mav.addObject("houseImages", houseImages);
		mav.addObject("isFavorite", isFavorite);
		mav.addObject("favoriteCount", favoriteCount);
		mav.addObject("isLoggedIn", true);
		mav.addObject("currentUser", currentUser);
		mav.addObject("similarHouses", similarHouses);
		mav.addObject("similarHouseImages", createHouseImagesMap(similarHouses));
		mav.addObject("createdAtDate", createdAtDate);

		return mav;
	}

	/** ================= API สำหรับจัดการรายการโปรด ================== */
	@PostMapping("/api/favorites/toggle")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> toggleFavorite(@RequestParam Integer houseId, HttpSession session) {
		Map<String, Object> response = new HashMap<>();

		User currentUser = (User) session.getAttribute("user");
		if (currentUser == null) {
			response.put("success", false);
			response.put("message", "กรุณาเข้าสู่ระบบก่อน");
			return ResponseEntity.ok(response);
		}

		// ตรวจสอบว่าบ้านมีอยู่จริงหรือไม่
		if (!houseService.existsById(houseId)) {
			response.put("success", false);
			response.put("message", "ไม่พบข้อมูลบ้าน");
			return ResponseEntity.ok(response);
		}

		// สลับสถานะรายการโปรด
		boolean isNowFavorite = favoriteService.toggleFavorite(currentUser.getId(), houseId);
		long favoriteCount = favoriteService.countHouseFavorites(houseId);

		response.put("success", true);
		response.put("isFavorite", isNowFavorite);
		response.put("favoriteCount", favoriteCount);
		response.put("message", isNowFavorite ? "เพิ่มในรายการโปรดแล้ว" : "ลบจากรายการโปรดแล้ว");

		return ResponseEntity.ok(response);
	}


	/** ================= หน้ารายการโปรดของผู้ใช้ ================== */
	@GetMapping("/favorites")
	public ModelAndView userFavorites(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, HttpSession session) {
		ModelAndView mav = new ModelAndView("userFavorites");

		User currentUser = (User) session.getAttribute("user");
		if (currentUser == null) {
			mav.setViewName("redirect:/login");
			return mav;
		}

		// หารายการโปรดของผู้ใช้
		var favoritesPage = favoriteService.getUserFavorites(currentUser.getId(), House.HouseStatus.APPROVED,
				PageRequest.of(page, size));

		List<House> favoriteHouses = favoritesPage.getContent().stream().map(favorite -> favorite.getHouse()).toList();

		mav.addObject("favoriteHouses", favoriteHouses);
		mav.addObject("favoriteHouseImages", createHouseImagesMap(favoriteHouses));
		mav.addObject("currentPage", page);
		mav.addObject("totalPages", favoritesPage.getTotalPages());
		mav.addObject("totalFavorites", favoritesPage.getTotalElements());

		return mav;
	}

	


}
