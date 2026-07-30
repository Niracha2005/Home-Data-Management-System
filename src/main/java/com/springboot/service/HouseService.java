package com.springboot.service;

import com.springboot.model.House;
import com.springboot.model.House.HouseStatus;
import com.springboot.model.House.HouseType;
import com.springboot.model.User;
import com.springboot.repository.HouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HouseService {

    @Autowired
    private HouseRepository houseRepository;

    // =================== สำหรับหน้าเว็บผู้ใช้ (HouseController) ===================

    /**
     * บันทึกบ้านใหม่หรือแก้ไขบ้าน
     */
    public House save(House house) {
        return houseRepository.save(house);
    }

    /**
     * หาบ้านด้วย ID
     */
    public Optional<House> findById(Integer id) {
        return houseRepository.findById(id);
    }

    /**
     * หาบ้านทั้งหมดของผู้ใช้
     */
    public List<House> findByUser(User user) {
        return houseRepository.findByUser(user);
    }

    /**
     * ค้นหาบ้านตามเงื่อนไขหลายตัว เช่น สถานะ, ประเภท, จังหวัด, ราคา, ขนาด, จำนวนห้องนอน, หมวดหมู่
     */
    public Page<House> findHousesWithFilters(HouseStatus status, HouseType type, String province,
                                             String district, Double minPrice, Double maxPrice,
                                             Integer minBedrooms, Integer maxBedrooms,
                                             Double minArea, Double maxArea,
                                             Integer categoryId, Pageable pageable) {
        return houseRepository.findHousesWithFilters(status, type, province, district, minPrice, maxPrice,
                minBedrooms, maxBedrooms, minArea, maxArea, categoryId, pageable);
    }

    /**
     * หาบ้านล่าสุด (เรียงจากวันที่สร้าง) 
     */
    public Page<House> findLatestHouses(HouseStatus status, Pageable pageable) {
        return houseRepository.findByStatusOrderByCreatedAtDesc(status, pageable);
    }

    /**
     * หาบ้านแนะนำ (featured) 
     */
    public Page<House> findFeaturedHouses(HouseStatus status, Pageable pageable) {
        return houseRepository.findByFeaturedTrueAndStatus(status, pageable);
    }

    /**
     * เพิ่มจำนวนครั้งที่ผู้ใช้งานดูบ้าน
     */
    public House incrementViewCount(Integer houseId) {
        Optional<House> optionalHouse = findById(houseId);
        if (optionalHouse.isPresent()) {
            House house = optionalHouse.get();
            house.setViewCount(house.getViewCount() + 1);
            return houseRepository.save(house);
        }
        return null;
    }

    /**
     * ตรวจสอบว่าบ้านมีอยู่จริงหรือไม่
     */
    public boolean existsById(Integer id) {
        return houseRepository.existsById(id);
    }

    /**
     * ลบบ้านตาม ID
     */
    public void deleteById(Integer id) {
        houseRepository.deleteById(id);
    }

    // =================== สำหรับ Admin (AdminController) ===================

    /**
     * นับจำนวนบ้านทั้งหมด
     */
    public long count() {
        return houseRepository.count();
    }

    /**
     * นับจำนวนบ้านตามสถานะ
     */
    public long countByStatus(HouseStatus status) {
        return houseRepository.countByStatus(status);
    }

    /**
     * หาบ้านตามสถานะ (ใช้สำหรับ admin หน้า manage posts)
     */
    public Page<House> findByStatus(HouseStatus status, Pageable pageable) {
        return houseRepository.findByStatus(status, pageable);
    }

    /**
     * หาบ้านทั้งหมด (ใช้สำหรับ admin dashboard)
     */
    public List<House> findAll() {
        return houseRepository.findAll();
    }

    /**
     * อนุมัติบ้าน (เปลี่ยนสถานะเป็น APPROVED)
     */
    public House approveHouse(Integer houseId) {
        Optional<House> optionalHouse = findById(houseId);
        if (optionalHouse.isPresent()) {
            House house = optionalHouse.get();
            house.setStatus(HouseStatus.APPROVED);
            return houseRepository.save(house);
        }
        return null;
    }

    /**
     * ปฏิเสธบ้าน (เปลี่ยนสถานะเป็น REJECTED)
     */
    public House rejectHouse(Integer houseId, String reason) {
        Optional<House> optionalHouse = findById(houseId);
        if (optionalHouse.isPresent()) {
            House house = optionalHouse.get();
            house.setStatus(HouseStatus.REJECTED);
            return houseRepository.save(house);
        }
        return null;
    }
}
