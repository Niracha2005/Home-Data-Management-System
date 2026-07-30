package com.springboot.model;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.springboot.SpringBootApplicationMain;
import com.springboot.repository.*;

public class Run {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootApplicationMain.class, args);

		// ดึง Repository และ Service ที่ต้องใช้
		UserRepository userRepository = context.getBean(UserRepository.class);
		CategoryRepository categoryRepository = context.getBean(CategoryRepository.class);
		HouseRepository houseRepository = context.getBean(HouseRepository.class);
		HouseImageRepository houseImageRepository = context.getBean(HouseImageRepository.class);
		PasswordEncoder passwordEncoder = context.getBean(PasswordEncoder.class);

		try {
			// ตรวจสอบว่ามีข้อมูลแล้วหรือไม่
			if (userRepository.count() > 0) {
				System.out.println("✅ ข้อมูลมีอยู่แล้ว - ข้ามการเพิ่มข้อมูลพื้นฐาน");
				return;
			}

			System.out.println(" กำลังเพิ่มข้อมูลพื้นฐานของระบบ...");

			// 1. สร้าง Admin เท่านั้น (User จะมาจากการสมัครสมาชิก)
			System.out.println("👤 กำลังสร้าง Admin...");

			User admin = new User();
			admin.setName("admin");
			admin.setEmail("admin@house.com");
			admin.setPassword(passwordEncoder.encode("admin123"));
			admin.setFirstName("ผู้ดูแล");
			admin.setLastName("ระบบ");
			admin.setPhoneNumber("02-123-4567");
			admin.setRole(User.Role.ADMIN);
			admin.setIsActive(true);
			admin.setCreatedAt(LocalDateTime.now());

			User savedAdmin = userRepository.save(admin);
			System.out.println("✅ สร้าง Admin สำเร็จ: ");

			// 2. สร้างหมวดหมู่ (จำเป็นสำหรับระบบ)
			System.out.println("🏷️ กำลังสร้างหมวดหมู่...");

			Category cat1 = new Category();
			cat1.setName("บ้านเดี่ยว");
			cat1.setDescription("บ้านเดี่ยวทั่วไป");
			cat1.setType(Category.CategoryType.SINGLE_HOUSE);

			Category cat2 = new Category();
			cat2.setName("บ้านแฝด");
			cat2.setDescription("บ้านแฝดสองหลัง");
			cat2.setType(Category.CategoryType.TWIN_HOUSE);

			Category cat3 = new Category();
			cat3.setName("ทาวน์เฮ้าส์");
			cat3.setDescription("บ้านแถวสองชั้น");
			cat3.setType(Category.CategoryType.TOWNHOUSE);

			Category cat4 = new Category();
			cat4.setName("คอนโดมิเนียม");
			cat4.setDescription("ห้องชุดในอาคารสูง");
			cat4.setType(Category.CategoryType.CONDO);

			List<Category> categories = Arrays.asList(cat1, cat2, cat3, cat4);
			List<Category> savedCategories = categoryRepository.saveAll(categories);
			System.out.println("✅ เพิ่มหมวดหมู่สำเร็จ " + savedCategories.size() + " หมวด");

			// 3. สร้างบ้านตัวอย่าง
			System.out.println("🏠 กำลังสร้างบ้านตัวอย่าง...");

			// สร้าง User ตัวอย่างสำหรับเป็นเจ้าของบ้านตัวอย่าง
			User demoUser = new User();
			demoUser.setName("demo_owner");
			demoUser.setEmail("demo@house.com");
			demoUser.setPassword(passwordEncoder.encode("owner1234"));
			demoUser.setFirstName("เจ้าของ");
			demoUser.setLastName("ตัวอย่าง");
			demoUser.setPhoneNumber("081-000-0000");
			demoUser.setRole(User.Role.USER);
			demoUser.setIsActive(true);
			demoUser.setCreatedAt(LocalDateTime.now());
			User savedDemoUser = userRepository.save(demoUser);
			
//============================================== 1 ================================================================
			House house1 = new House();
			house1.setTitle("บ้านเดี่ยว 2 ชั้น สไตล์โมเดิร์น");
			house1.setDescription("บ้านใหม่พร้อมเข้าอยู่ ออกแบบสวยงาม มี 3 ห้องนอน 2 ห้องน้ำ");
			house1.setPrice(4500000.0);
			house1.setType(House.HouseType.SALE);
			house1.setStatus(House.HouseStatus.APPROVED);
			house1.setAddress("123 หมู่บ้านสันทราย");
			house1.setSubDistrict("สันทรายเหนือ");
			house1.setDistrict("สันทราย");
			house1.setProvince("เชียงใหม่");
			house1.setPostalCode("50210");
			house1.setBedrooms(3);
			house1.setBathrooms(2);
			house1.setAreaSize(120.0);
			house1.setParkingSpaces(2);
			house1.setViewCount(0L);
			house1.setFeatured(true);
			house1.setUser(savedDemoUser);
			house1.setCategory(cat1); // บ้านเดี่ยว
			house1.setCreatedAt(LocalDateTime.now().minusDays(5));

//============================================== 2 ================================================================
			House house2 = new House();
			house2.setTitle("คอนโดหรูใจกลางเมือง");
			house2.setDescription("คอนโด 1 ห้องนอน วิวสวย เฟอร์ครบ พร้อมอยู่");
			house2.setPrice(18000.0);
			house2.setType(House.HouseType.RENT);
			house2.setStatus(House.HouseStatus.APPROVED);
			house2.setAddress("456 ถนนอุทยาน");
			house2.setSubDistrict("เมืองตาก");
			house2.setDistrict("เมืองตาก");
			house2.setProvince("ตาก");
			house2.setPostalCode("63000");
			house2.setBedrooms(1);
			house2.setBathrooms(1);
			house2.setAreaSize(35.0);
			house2.setParkingSpaces(1);
			house2.setViewCount(0L);
			house2.setFeatured(false);
			house2.setUser(savedDemoUser);
			house2.setCategory(cat4); // คอนโด
			house2.setCreatedAt(LocalDateTime.now().minusDays(3));

//============================================== 3 ================================================================
			House house3 = new House();
			house3.setTitle("ทาวน์เฮ้าส์ในโครงการ");
			house3.setDescription("ทาวน์เฮ้าส์ 3 ชั้น ใกล้โลตัส บิ๊กซี");
			house3.setPrice(2800000.0);
			house3.setType(House.HouseType.SALE);
			house3.setStatus(House.HouseStatus.APPROVED);
			house3.setAddress("789 หมู่บ้านพฤกษา รามอินทรา");
			house3.setSubDistrict("คันนายาว");
			house3.setDistrict("คันนายาว");
			house3.setProvince("กรุงเทพมหานคร");
			house3.setPostalCode("10230");
			house3.setBedrooms(3);
			house3.setBathrooms(2);
			house3.setAreaSize(100.0);
			house3.setParkingSpaces(1);
			house3.setViewCount(0L);
			house3.setFeatured(false);
			house3.setUser(savedDemoUser);
			house3.setCategory(cat3); // ทาวน์เฮ้าส์
			house3.setCreatedAt(LocalDateTime.now().minusDays(1));

			//============================================== 4 ================================================================
			House house4 = new House();
			house4.setTitle("บ้านแฝดในโครงการ");
			house4.setDescription("บ้านแฝด 2 ชั้น ใกล้สวนสาธารณะ");
			house4.setPrice(3500000.0);
			house4.setType(House.HouseType.RENT);
			house4.setStatus(House.HouseStatus.APPROVED);
			house4.setAddress("202 หมู่บ้านสวนดอก");
			house4.setSubDistrict("สวนดอก");
			house4.setDistrict("เมืองเชียงใหม่");
			house4.setProvince("เชียงใหม่");
			house4.setPostalCode("50200");
			house4.setBedrooms(3);
			house4.setBathrooms(2);
			house4.setAreaSize(110.0);
			house4.setParkingSpaces(2);
			house4.setViewCount(0L);
			house4.setFeatured(false);
			house4.setUser(savedDemoUser);
			house4.setCategory(cat2); // บ้านแฝด
			house4.setCreatedAt(LocalDateTime.now().minusDays(1));

//============================================== 5 ================================================================
			House house5 = new House();
			house5.setTitle("บ้านเดี่ยวสไตล์คันทรี่");
			house5.setDescription("บ้านเดี่ยวสไตล์คันทรี่ 2 ชั้น พร้อมสวนด้านหน้า");
			house5.setPrice(5000000.0);
			house5.setType(House.HouseType.SALE);
			house5.setStatus(House.HouseStatus.APPROVED);
			house5.setAddress("303 ถนนสิงหราช");
			house5.setSubDistrict("แม่สอด");
			house5.setDistrict("แม่สอด");
			house5.setProvince("ตาก");
			house5.setPostalCode("63110");
			house5.setBedrooms(4);
			house5.setBathrooms(3);
			house5.setAreaSize(150.0);
			house5.setParkingSpaces(2);
			house5.setViewCount(0L);
			house5.setFeatured(false);
			house5.setUser(savedDemoUser);
			house5.setCategory(cat1);
			house5.setCreatedAt(LocalDateTime.now().minusDays(2));

//============================================== 6 ================================================================
			House house6 = new House();
			house6.setTitle("คอนโดมิเนียมใกล้ BTS");
			house6.setDescription("คอนโด 2 ห้องนอน วิวเมือง เฟอร์ครบพร้อมอยู่");
			house6.setPrice(25000.0);
			house6.setType(House.HouseType.RENT);
			house6.setStatus(House.HouseStatus.APPROVED);
			house6.setAddress("303 ถนนอโศก");
			house6.setSubDistrict("คลองเตย");
			house6.setDistrict("คลองเตย");
			house6.setProvince("กรุงเทพมหานคร");
			house6.setPostalCode("10110");
			house6.setBedrooms(2);
			house6.setBathrooms(2);
			house6.setAreaSize(60.0);
			house6.setParkingSpaces(1);
			house6.setViewCount(0L);
			house6.setFeatured(false);
			house6.setUser(savedDemoUser);
			house6.setCategory(cat4);
			house6.setCreatedAt(LocalDateTime.now().minusDays(2));

//============================================== 7 ================================================================
			House house7 = new House();
			house7.setTitle("ทาวน์เฮ้าส์ 2 ชั้น ใกล้ตลาด");
			house7.setDescription("ทาวน์เฮ้าส์ 2 ชั้น ใกล้ตลาดและร้านค้า");
			house7.setPrice(2200000.0);
			house7.setType(House.HouseType.SALE);
			house7.setStatus(House.HouseStatus.APPROVED);
			house7.setAddress("505 ถนนห้วยแก้ว");
			house7.setSubDistrict("สุเทพ");
			house7.setDistrict("เมืองเชียงใหม่");
			house7.setProvince("เชียงใหม่");
			house7.setPostalCode("50200");
			house7.setBedrooms(3);
			house7.setBathrooms(2);
			house7.setAreaSize(90.0);
			house7.setParkingSpaces(1);
			house7.setViewCount(0L);
			house7.setFeatured(false);
			house7.setUser(savedDemoUser);
			house7.setCategory(cat3);
			house7.setCreatedAt(LocalDateTime.now().minusDays(1));

//============================================== 8 ================================================================
			House house8 = new House();
			house8.setTitle("บ้านแฝดสไตล์โมเดิร์น");
			house8.setDescription("บ้านแฝด 2 ชั้น ดีไซน์ทันสมัย");
			house8.setPrice(3800000.0);
			house8.setType(House.HouseType.SALE);
			house8.setStatus(House.HouseStatus.APPROVED);
			house8.setAddress("606 ถนนอุทยาน");
			house8.setSubDistrict("เมืองตาก");
			house8.setDistrict("เมืองตาก");
			house8.setProvince("ตาก");
			house8.setPostalCode("63000");
			house8.setBedrooms(3);
			house8.setBathrooms(2);
			house8.setAreaSize(115.0);
			house8.setParkingSpaces(2);
			house8.setViewCount(0L);
			house8.setFeatured(true);
			house8.setUser(savedDemoUser);
			house8.setCategory(cat2);
			house8.setCreatedAt(LocalDateTime.now().minusDays(3));

//============================================== 9 ================================================================
			House house9 = new House();
			house9.setTitle("บ้านเดี่ยว 1 ชั้น ร่มรื่น");
			house9.setDescription("บ้านเดี่ยว 1 ชั้น พร้อมสวนขนาดใหญ่");
			house9.setPrice(3200000.0);
			house9.setType(House.HouseType.SALE);
			house9.setStatus(House.HouseStatus.APPROVED);
			house9.setAddress("606 หมู่บ้านสุขสวัสดิ์");
			house9.setSubDistrict("บางปะกอก");
			house9.setDistrict("บางขุนเทียน");
			house9.setProvince("กรุงเทพมหานคร");
			house9.setPostalCode("10150");
			house9.setBedrooms(3);
			house9.setBathrooms(2);
			house9.setAreaSize(130.0);
			house9.setParkingSpaces(2);
			house9.setViewCount(0L);
			house9.setFeatured(false);
			house9.setUser(savedDemoUser);
			house9.setCategory(cat1);
			house9.setCreatedAt(LocalDateTime.now().minusDays(1));

//============================================== 10 ================================================================
			House house10 = new House();
			house10.setTitle("คอนโดวิวแม่น้ำ");
			house10.setDescription("คอนโดหรู 1 ห้องนอน พร้อมระเบียงวิวแม่น้ำ");
			house10.setPrice(20000.0);
			house10.setType(House.HouseType.RENT);
			house10.setStatus(House.HouseStatus.APPROVED);
			house10.setAddress("707 ถนนช้างคลาน");
			house10.setSubDistrict("ช้างคลาน");
			house10.setDistrict("เมืองเชียงใหม่");
			house10.setProvince("เชียงใหม่");
			house10.setPostalCode("50100");
			house10.setBedrooms(1);
			house10.setBathrooms(1);
			house10.setAreaSize(45.0);
			house10.setParkingSpaces(1);
			house10.setViewCount(0L);
			house10.setFeatured(true);
			house10.setUser(savedDemoUser);
			house10.setCategory(cat4);
			house10.setCreatedAt(LocalDateTime.now().minusDays(2));


//============================================== 11 ================================================================
			House house11 = new House();
			house11.setTitle("บ้านเดี่ยวสวนเชียงใหม่");
			house11.setDescription("บ้านเดี่ยวพร้อมสวนเขียวขจี");
			house11.setPrice(15000.0);
			house11.setType(House.HouseType.RENT);
			house11.setStatus(House.HouseStatus.APPROVED);
			house11.setAddress("123 หมู่ 5 ตำบลสุเทพ");
			house11.setSubDistrict("สุเทพ");
			house11.setDistrict("เมืองเชียงใหม่");
			house11.setProvince("เชียงใหม่");
			house11.setPostalCode("50200");
			house11.setBedrooms(3);
			house11.setBathrooms(2);
			house11.setAreaSize(120.0);
			house11.setParkingSpaces(2);
			house11.setViewCount(0L);
			house11.setFeatured(false);
			house11.setUser(savedDemoUser);
			house11.setCategory(cat1);
			house11.setCreatedAt(LocalDateTime.now().minusDays(5));
//============================================== 12 ================================================================

			House house12 = new House();
			house12.setTitle("ทาวน์เฮ้าส์ใจกลางขอนแก่น");
			house12.setDescription("บ้านแถวสองชั้น ใกล้ห้างสรรพสินค้า");
			house12.setPrice(12000.0);
			house12.setType(House.HouseType.SALE);
			house12.setStatus(House.HouseStatus.APPROVED);
			house12.setAddress("456 ถนนกลางเมือง");
			house12.setSubDistrict("ในเมือง");
			house12.setDistrict("เมืองขอนแก่น");
			house12.setProvince("ขอนแก่น");
			house12.setPostalCode("40000");
			house12.setBedrooms(2);
			house12.setBathrooms(2);
			house12.setAreaSize(90.0);
			house12.setParkingSpaces(1);
			house12.setViewCount(0L);
			house12.setFeatured(true);
			house12.setUser(savedDemoUser);
			house12.setCategory(cat3);
			house12.setCreatedAt(LocalDateTime.now().minusDays(3));
// ============================================== 13 ================================================================

			House house13 = new House();
			house13.setTitle("บ้านแฝด 2 ชั้น โครงการบ้านสวนตาก");
			house13.setDescription("บ้านแฝดสองชั้นพร้อมสวนเล็ก");
			house13.setPrice(14000.0);
			house13.setType(House.HouseType.RENT);
			house13.setStatus(House.HouseStatus.APPROVED);
			house13.setAddress("789 ซอยชุมชนใหม่");
			house13.setSubDistrict("เมืองตาก");
			house13.setDistrict("เมืองตาก");
			house13.setProvince("ตาก");
			house13.setPostalCode("63000");
			house13.setBedrooms(3);
			house13.setBathrooms(2);
			house13.setAreaSize(110.0);
			house13.setParkingSpaces(1);
			house13.setViewCount(0L);
			house13.setFeatured(false);
			house13.setUser(savedDemoUser);
			house13.setCategory(cat2);
			house13.setCreatedAt(LocalDateTime.now().minusDays(7));

// ============================================== 14 ================================================================
			House house14 = new House();
			house14.setTitle("บ้านเดี่ยวสไตล์โมเดิร์น ใกล้ห้างเมญ่า");
			house14.setDescription("คอนโดใหม่ ใจกลางเมืองเชียงใหม่");
			house14.setPrice(20000.0);
			house14.setType(House.HouseType.SALE);
			house14.setStatus(House.HouseStatus.APPROVED);
			house14.setAddress("101 ถนนนิมมานเหมินท์");
			house14.setSubDistrict("สุเทพ");
			house14.setDistrict("เมืองเชียงใหม่");
			house14.setProvince("เชียงใหม่");
			house14.setPostalCode("50200");
			house14.setBedrooms(1);
			house14.setBathrooms(1);
			house14.setAreaSize(50.0);
			house14.setParkingSpaces(1);
			house14.setViewCount(0L);
			house14.setFeatured(true);
			house14.setUser(savedDemoUser);
			house14.setCategory(cat4);
			house14.setCreatedAt(LocalDateTime.now().minusDays(2));

// ============================================== 15 ================================================================
			House house15 = new House();
			house15.setTitle("บ้านเดี่ยว 2 ชั้น โครงการบ้านสวนเมืองใหม่");
			house15.setDescription("บ้านเดี่ยวพร้อมสวนหลังบ้าน");
			house15.setPrice(16000.0);
			house15.setType(House.HouseType.RENT);
			house15.setStatus(House.HouseStatus.APPROVED);
			house15.setAddress("22 หมู่ 3 ตำบลในเมือง");
			house15.setSubDistrict("ในเมือง");
			house15.setDistrict("เมืองขอนแก่น");
			house15.setProvince("ขอนแก่น");
			house15.setPostalCode("40000");
			house15.setBedrooms(3);
			house15.setBathrooms(2);
			house15.setAreaSize(125.0);
			house15.setParkingSpaces(2);
			house15.setViewCount(0L);
			house15.setFeatured(false);
			house15.setUser(savedDemoUser);
			house15.setCategory(cat1);
			house15.setCreatedAt(LocalDateTime.now().minusDays(4));

			House house16 = new House();
			house16.setTitle("บ้านแฝดหลังมุม โครงการบ้านสวนธน");
			house16.setDescription("บ้านแฝดสองชั้นพร้อมลานจอดรถ");
			house16.setPrice(14500.0);
			house16.setType(House.HouseType.SALE);
			house16.setStatus(House.HouseStatus.APPROVED);
			house16.setAddress("34 ซอยสวนดอก");
			house16.setSubDistrict("สวนดอก");
			house16.setDistrict("เมืองเชียงใหม่");
			house16.setProvince("เชียงใหม่");
			house16.setPostalCode("50200");
			house16.setBedrooms(2);
			house16.setBathrooms(2);
			house16.setAreaSize(95.0);
			house16.setParkingSpaces(1);
			house16.setViewCount(0L);
			house16.setFeatured(true);
			house16.setUser(savedDemoUser);
			house16.setCategory(cat2);
			house16.setCreatedAt(LocalDateTime.now().minusDays(6));
			
			//============================================== 17 ================================================================
			House house17 = new House();
			house17.setTitle("ทาวน์เฮ้าส์ 3 ชั้น ใกล้ Central Plaza");
			house17.setDescription("ทาวน์เฮ้าส์สามชั้น ทำเลดี ใกล้ห้างและโรงพยาบาล");
			house17.setPrice(3200000.0);
			house17.setType(House.HouseType.SALE);
			house17.setStatus(House.HouseStatus.APPROVED);
			house17.setAddress("88 ถนนศูนย์การค้า");
			house17.setSubDistrict("ในเมือง");
			house17.setDistrict("เมืองขอนแก่น");
			house17.setProvince("ขอนแก่น");
			house17.setPostalCode("40000");
			house17.setBedrooms(3);
			house17.setBathrooms(3);
			house17.setAreaSize(105.0);
			house17.setParkingSpaces(2);
			house17.setViewCount(0L);
			house17.setFeatured(false);
			house17.setUser(savedDemoUser);
			house17.setCategory(cat3);
			house17.setCreatedAt(LocalDateTime.now().minusDays(8));

			//============================================== 18 ================================================================
			House house18 = new House();
			house18.setTitle("คอนโดมิเนียม ใกล้มหาวิทยาลัย");
			house18.setDescription("คอนโดสตูดิโอ เหมาะสำหรับนักศึกษา พร้อมเฟอร์นิเจอร์");
			house18.setPrice(8500.0);
			house18.setType(House.HouseType.RENT);
			house18.setStatus(House.HouseStatus.APPROVED);
			house18.setAddress("555 ถนนมหาวิทยาลัย");
			house18.setSubDistrict("ช้างเผือก");
			house18.setDistrict("เมืองเชียงใหม่");
			house18.setProvince("เชียงใหม่");
			house18.setPostalCode("50300");
			house18.setBedrooms(1);
			house18.setBathrooms(1);
			house18.setAreaSize(28.0);
			house18.setParkingSpaces(1);
			house18.setViewCount(0L);
			house18.setFeatured(false);
			house18.setUser(savedDemoUser);
			house18.setCategory(cat4);
			house18.setCreatedAt(LocalDateTime.now().minusDays(1));

			//============================================== 19 ================================================================
			House house19 = new House();
			house19.setTitle("บ้านเดี่ยว 2 ชั้น พร้อมสระว่ายน้ำ");
			house19.setDescription("บ้านเดี่ยวหรู มีสระว่ายน้ำส่วนตัว สวนสวย");
			house19.setPrice(7800000.0);
			house19.setType(House.HouseType.SALE);
			house19.setStatus(House.HouseStatus.APPROVED);
			house19.setAddress("99 หมู่บ้านเดอะแกรนด์");
			house19.setSubDistrict("สาทร");
			house19.setDistrict("สาทร");
			house19.setProvince("กรุงเทพมหานคร");
			house19.setPostalCode("10120");
			house19.setBedrooms(4);
			house19.setBathrooms(4);
			house19.setAreaSize(200.0);
			house19.setParkingSpaces(3);
			house19.setViewCount(0L);
			house19.setFeatured(true);
			house19.setUser(savedDemoUser);
			house19.setCategory(cat1);
			house19.setCreatedAt(LocalDateTime.now().minusDays(10));

			//============================================== 20 ================================================================
			House house20 = new House();
			house20.setTitle("บ้านแฝด 2 ชั้น โครงการใหม่");
			house20.setDescription("บ้านแฝดสองชั้นใหม่ พร้อมโอน ราคาพิเศษ");
			house20.setPrice(2950000.0);
			house20.setType(House.HouseType.SALE);
			house20.setStatus(House.HouseStatus.APPROVED);
			house20.setAddress("77 หมู่บ้านพฤกษา");
			house20.setSubDistrict("แม่สอด");
			house20.setDistrict("แม่สอด");
			house20.setProvince("ตาก");
			house20.setPostalCode("63110");
			house20.setBedrooms(3);
			house20.setBathrooms(2);
			house20.setAreaSize(100.0);
			house20.setParkingSpaces(2);
			house20.setViewCount(0L);
			house20.setFeatured(false);
			house20.setUser(savedDemoUser);
			house20.setCategory(cat2);
			house20.setCreatedAt(LocalDateTime.now().minusDays(5));

			// อัพเดทการบันทึกให้รวมบ้าน 20 หลัง
			List<House> savedHouses = Arrays.asList(house1, house2, house3, house4, house5, house6, house7, house8,
			        house9, house10, house11, house12, house13, house14, house15, house16, house17, house18, house19, house20);
			List<House> savedMoreHouses = houseRepository.saveAll(savedHouses);
			System.out.println("✅ เพิ่มบ้านตัวอย่างสำเร็จ " + savedMoreHouses.size() + " หลัง");

//===================================================================================================
			// 4. เพิ่มรูปภาพตัวอย่าง
			System.out.println("📸 กำลังเพิ่มรูปภาพตัวอย่าง...");

			// บ้าน 1: บ้านเดี่ยว
			House firstHouse = savedHouses.get(0);
			HouseImage firstHouseMain = new HouseImage();
			firstHouseMain.setFileName("house1_main.jpg");
			firstHouseMain.setFilePath("/images/house1_main.jpg");
			firstHouseMain.setIsMain(true);
			firstHouseMain.setHouse(firstHouse);

			HouseImage firstHouseSub = new HouseImage();
			firstHouseSub.setFileName("house1_sub.jpg");
			firstHouseSub.setFilePath("/images/house1_sub.jpg");
			firstHouseSub.setIsMain(false);
			firstHouseSub.setHouse(firstHouse);

			houseImageRepository.saveAll(Arrays.asList(firstHouseMain, firstHouseSub));

			// บ้าน 2: คอนโด
			House secondHouse = savedHouses.get(1);
			HouseImage secondHouseMain = new HouseImage();
			secondHouseMain.setFileName("Condo_main.jpg");
			secondHouseMain.setFilePath("/images/Condo_main.jpg");
			secondHouseMain.setIsMain(true);
			secondHouseMain.setHouse(secondHouse);

			HouseImage secondHouseSub = new HouseImage();
			secondHouseSub.setFileName("Condo_sub.jpg");
			secondHouseSub.setFilePath("/images/Condo_sub.jpg");
			secondHouseSub.setIsMain(false);
			secondHouseSub.setHouse(secondHouse);

			houseImageRepository.saveAll(Arrays.asList(secondHouseMain, secondHouseSub));

			// บ้าน 3: ทาวน์เฮ้าส์
			House thirdHouse = savedHouses.get(2);
			HouseImage thirdHouseMain = new HouseImage();
			thirdHouseMain.setFileName("Townhouse_main.jpg");
			thirdHouseMain.setFilePath("/images/Townhouse_main.jpg");
			thirdHouseMain.setIsMain(true);
			thirdHouseMain.setHouse(thirdHouse);

			HouseImage thirdHouseSub = new HouseImage();
			thirdHouseSub.setFileName("Townhouse_sub.jpg");
			thirdHouseSub.setFilePath("/images/Townhouse_sub.jpg");
			thirdHouseSub.setIsMain(false);
			thirdHouseSub.setHouse(thirdHouse);

			houseImageRepository.saveAll(Arrays.asList(thirdHouseMain, thirdHouseSub));

			// บ้าน 4: บ้านแฝด
			House fourthHouse = savedHouses.get(3);
			HouseImage fourthHouseMain = new HouseImage();
			fourthHouseMain.setFileName("house2_main.jpg");
			fourthHouseMain.setFilePath("/images/house2_main.jpg");
			fourthHouseMain.setIsMain(true);
			fourthHouseMain.setHouse(fourthHouse);

			HouseImage fourthHouseSub = new HouseImage();
			fourthHouseSub.setFileName("house2_sub.jpg");
			fourthHouseSub.setFilePath("/images/house2_sub.jpg");
			fourthHouseSub.setIsMain(false);
			fourthHouseSub.setHouse(fourthHouse);

			houseImageRepository.saveAll(Arrays.asList(fourthHouseMain, fourthHouseSub));

			// บ้าน 5 บ้านเดี่ยว
			House firstHouse2 = savedHouses.get(4);
			HouseImage house5Main = new HouseImage();
			house5Main.setFileName("houses1_5_main.jpeg");
			house5Main.setFilePath("/images/houses1_5_main.jpeg");
			house5Main.setIsMain(true);
			house5Main.setHouse(firstHouse2);

			HouseImage house5Sub = new HouseImage();
			house5Sub.setFileName("house1_5_sub.jpeg");
			house5Sub.setFilePath("/images/house1_5_sub.jpeg");
			house5Sub.setIsMain(false);
			house5Sub.setHouse(firstHouse2);

			houseImageRepository.saveAll(Arrays.asList(house5Main, house5Sub));

			// บ้าน 6คอนโด
			House secondHouse2 = savedHouses.get(5);
			HouseImage house6Main = new HouseImage();
			house6Main.setFileName("cundo_6_main.jpg");
			house6Main.setFilePath("/images/cundo_6_main.jpg");
			house6Main.setIsMain(true);
			house6Main.setHouse(secondHouse2);

			HouseImage house6Sub = new HouseImage();
			house6Sub.setFileName("condo_6_sub.jpg");
			house6Sub.setFilePath("/images/condo_6_sub.jpg");
			house6Sub.setIsMain(false);
			house6Sub.setHouse(secondHouse2);

			houseImageRepository.saveAll(Arrays.asList(house6Main, house6Sub));

			// บ้าน 7 ทาวเฮ้า
			House fthirdHouse2 = savedHouses.get(6);
			HouseImage house7Main = new HouseImage();
			house7Main.setFileName("Townhouse_7_main.jpg");
			house7Main.setFilePath("/images/Townhouse_7_main.jpg");
			house7Main.setIsMain(true);
			house7Main.setHouse(fthirdHouse2);

			HouseImage house7Sub = new HouseImage();
			house7Sub.setFileName("Townhouse_7_sub.jpg");
			house7Sub.setFilePath("/images/Townhouse_7_sub.jpg");
			house7Sub.setIsMain(false);
			house7Sub.setHouse(fthirdHouse2);

			houseImageRepository.saveAll(Arrays.asList(house7Main, house7Sub));

			// บ้าน 8บ้านแฝด
			House fourthHouse3 = savedHouses.get(7);
			HouseImage house8Main = new HouseImage();
			house8Main.setFileName("houses2_8_main.jpg");
			house8Main.setFilePath("/images/houses2_8_main.jpg");
			house8Main.setIsMain(true);
			house8Main.setHouse(fourthHouse3);

			HouseImage house8Sub = new HouseImage();
			house8Sub.setFileName("houses2_8_sub.jpg");
			house8Sub.setFilePath("/images/houses2_8_sub.jpg");
			house8Sub.setIsMain(false);
			house8Sub.setHouse(fourthHouse3);

			houseImageRepository.saveAll(Arrays.asList(house8Main, house8Sub));

			// บ้าน 9บ้านเดี่ยว
			House firstHouse3 = savedHouses.get(8);
			HouseImage house9Main = new HouseImage();
			house9Main.setFileName("houses1_9_main.jpg");
			house9Main.setFilePath("/images/houses1_9_main.jpg");
			house9Main.setIsMain(true);
			house9Main.setHouse(firstHouse3);

			HouseImage house9Sub = new HouseImage();
			house9Sub.setFileName("houses1_9_sub.jpeg");
			house9Sub.setFilePath("/images/houses1_9_sub.jpeg");
			house9Sub.setIsMain(false);
			house9Sub.setHouse(firstHouse3);

			houseImageRepository.saveAll(Arrays.asList(house9Main, house9Sub));

			// บ้าน 10คอนโด
			House condo2 = savedHouses.get(9);
			HouseImage house10Main = new HouseImage();
			house10Main.setFileName("condo_10_main.jpg");
			house10Main.setFilePath("/images/condo_10_main.jpg");
			house10Main.setIsMain(true);
			house10Main.setHouse(condo2);

			HouseImage house10Sub = new HouseImage();
			house10Sub.setFileName("condo_10_sub.jpg");
			house10Sub.setFilePath("/images/condo_10_sub.jpg");
			house10Sub.setIsMain(false);
			house10Sub.setHouse(condo2);

			houseImageRepository.saveAll(Arrays.asList(house10Main, house10Sub));

			// บ้าน 11บ้านเดี่ยว
			House firstHouse4 = savedHouses.get(10);
			HouseImage house11Main = new HouseImage();
			house11Main.setFileName("house11_main.jpg");
			house11Main.setFilePath("/images/house11_main.jpg");
			house11Main.setIsMain(true);
			house11Main.setHouse(firstHouse4);

			HouseImage house11Sub = new HouseImage();
			house11Sub.setFileName("house11_sub.jpg");
			house11Sub.setFilePath("/images/house11_sub.jpg");
			house11Sub.setIsMain(false);
			house11Sub.setHouse(firstHouse4);

			houseImageRepository.saveAll(Arrays.asList(house11Main, house11Sub));

			// บ้าน 12ทาวเฮ้า
			House thirdHouse2 = savedHouses.get(11);
			HouseImage house12Main = new HouseImage();
			house12Main.setFileName("house12_main.jpg");
			house12Main.setFilePath("/images/house12_main.jpg");
			house12Main.setIsMain(true);
			house12Main.setHouse(thirdHouse2);

			HouseImage house12Sub = new HouseImage();
			house12Sub.setFileName("house12_sub.jpg");
			house12Sub.setFilePath("/images/house12_sub.jpg");
			house12Sub.setIsMain(false);
			house12Sub.setHouse(thirdHouse2);

			houseImageRepository.saveAll(Arrays.asList(house12Main, house12Sub));

			// บ้าน 13 บ้านแฝด
			House fourthHouse5 = savedHouses.get(12);
			HouseImage house13Main = new HouseImage();
			house13Main.setFileName("house13_main.jpg");
			house13Main.setFilePath("/images/house13_main.jpg");
			house13Main.setIsMain(true);
			house13Main.setHouse(fourthHouse5);

			HouseImage house13Sub = new HouseImage();
			house13Sub.setFileName("house13_sub.jpg");
			house13Sub.setFilePath("/images/house13_sub.jpg");
			house13Sub.setIsMain(false);
			house13Sub.setHouse(fourthHouse5);

			houseImageRepository.saveAll(Arrays.asList(house13Main, house13Sub));

			// บ้าน 14 คอนโด
			House condo14 = savedHouses.get(13);
			HouseImage house14Main = new HouseImage();
			house14Main.setFileName("house14_main.jpg");
			house14Main.setFilePath("/images/house14_main.jpg");
			house14Main.setIsMain(true);
			house14Main.setHouse(condo14);

			HouseImage house14Sub = new HouseImage();
			house14Sub.setFileName("house14_sub.jpg");
			house14Sub.setFilePath("/images/house14_sub.jpg");
			house14Sub.setIsMain(false);
			house14Sub.setHouse(condo14);

			houseImageRepository.saveAll(Arrays.asList(house14Main, house14Sub));

			// บ้าน 15 บ้านเดี่ยว
			House firstHouse15 = savedHouses.get(14);
			HouseImage house15Main = new HouseImage();
			house15Main.setFileName("house15_main.jpg");
			house15Main.setFilePath("/images/house15_main.jpg");
			house15Main.setIsMain(true);
			house15Main.setHouse(firstHouse15);

			HouseImage house15Sub = new HouseImage();
			house15Sub.setFileName("house15_sub.jpg");
			house15Sub.setFilePath("/images/house15_sub.jpg");
			house15Sub.setIsMain(false);
			house15Sub.setHouse(firstHouse15);

			houseImageRepository.saveAll(Arrays.asList(house15Main, house15Sub));

			// บ้าน 16 บ้านแฝด
			House fourthHouse16 = savedHouses.get(15);
			HouseImage house16Main = new HouseImage();
			house16Main.setFileName("house16_main.jpg");
			house16Main.setFilePath("/images/house16_main.jpg");
			house16Main.setIsMain(true);
			house16Main.setHouse(fourthHouse16);

			HouseImage house16Sub = new HouseImage();
			house16Sub.setFileName("house16_sub.jpg");
			house16Sub.setFilePath("/images/house16_sub.jpg");
			house16Sub.setIsMain(false);
			house16Sub.setHouse(fourthHouse16);

			houseImageRepository.saveAll(Arrays.asList(house16Main, house16Sub));
			
			// บ้าน 17 ทาวน์เฮ้าส์
			House fourthHouse17 = savedHouses.get(16);
			HouseImage house17Main = new HouseImage();
			house17Main.setFileName("house17_main.jpg");
			house17Main.setFilePath("/images/house17_main.jpg");
			house17Main.setIsMain(true);
			house17Main.setHouse(fourthHouse17);

			HouseImage house17Sub = new HouseImage();
			house17Sub.setFileName("house17_sub.jpg");
			house17Sub.setFilePath("/images/house17_sub.jpg");
			house17Sub.setIsMain(false);
			house17Sub.setHouse(fourthHouse17);

			houseImageRepository.saveAll(Arrays.asList(house17Main, house17Sub));

			// บ้าน 18 คอนโด
			House fourthHouse18 = savedHouses.get(17);
			HouseImage house18Main = new HouseImage();
			house18Main.setFileName("house18_main.jpg");
			house18Main.setFilePath("/images/house18_main.jpg");
			house18Main.setIsMain(true);
			house18Main.setHouse(fourthHouse18);

			HouseImage house18Sub = new HouseImage();
			house18Sub.setFileName("house18_sub.jpg");
			house18Sub.setFilePath("/images/house18_sub.jpg");
			house18Sub.setIsMain(false);
			house18Sub.setHouse(fourthHouse18);

			houseImageRepository.saveAll(Arrays.asList(house18Main, house18Sub));

			// บ้าน 19 บ้านเดี่ยวพร้อมสระ
			House fourthHouse19 = savedHouses.get(18);
			HouseImage house19Main = new HouseImage();
			house19Main.setFileName("house19_main.jpg");
			house19Main.setFilePath("/images/house19_main.jpg");
			house19Main.setIsMain(true);
			house19Main.setHouse(fourthHouse19);

			HouseImage house19Sub = new HouseImage();
			house19Sub.setFileName("house19_sub.jpg");
			house19Sub.setFilePath("/images/house19_sub.jpg");
			house19Sub.setIsMain(false);
			house19Sub.setHouse(fourthHouse19);

			houseImageRepository.saveAll(Arrays.asList(house19Main, house19Sub));

			// บ้าน 20 บ้านแฝด
			House fourthHouse20 = savedHouses.get(19);
			HouseImage house20Main = new HouseImage();
			house20Main.setFileName("house20_main.jpg");
			house20Main.setFilePath("/images/house20_main.jpg");
			house20Main.setIsMain(true);
			house20Main.setHouse(fourthHouse20);

			HouseImage house20Sub = new HouseImage();
			house20Sub.setFileName("house20_sub.jpg");
			house20Sub.setFilePath("/images/house20_sub.jpg");
			house20Sub.setIsMain(false);
			house20Sub.setHouse(fourthHouse20);

			houseImageRepository.saveAll(Arrays.asList(house20Main, house20Sub));

			System.out.println("✅ เพิ่มรูปหลักและรูปย่อยสำหรับทุกบ้านเรียบร้อยแล้ว");

		} catch (Exception e) {
			System.err.println("❌ เกิดข้อผิดพลาด: " + e.getMessage());
			e.printStackTrace();
		}

		// ปิดโปรแกรม (ถ้าต้องการ)
		System.exit(0);
	}
}