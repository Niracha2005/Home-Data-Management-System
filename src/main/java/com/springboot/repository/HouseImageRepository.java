package com.springboot.repository;

import com.springboot.model.HouseImage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface HouseImageRepository extends JpaRepository<HouseImage, Integer> {

    // ดึงรูปทั้งหมดของบ้าน เรียงให้รูปหลักอยู่ก่อน
    List<HouseImage> findByHouseIdOrderByIsMainDesc(int houseId);

    // ดึงเฉพาะรูปหลัก 1 รูป (isMain = true)
    Optional<HouseImage> findFirstByHouseIdAndIsMainTrue(int houseId);
}
