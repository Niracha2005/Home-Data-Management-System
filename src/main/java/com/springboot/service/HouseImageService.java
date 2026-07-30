package com.springboot.service;

import com.springboot.model.House;
import com.springboot.model.HouseImage;
import com.springboot.repository.HouseImageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class HouseImageService {

    @Autowired
    private HouseImageRepository houseImageRepository;

    /**
     * สร้าง Map<houseId, mainImagePath>
     * - ถ้ามีรูปหลัก (isMain = true) ใช้รูปนั้น
     * - ถ้าไม่มีรูปหลัก ใช้รูปแรก
     * - ถ้าไม่มีรูปเลย ใช้ default image
     */
    public Map<Integer, String> getHouseMainImagesMap(List<House> houses) {
        Map<Integer, String> houseImages = new HashMap<>();

        for (House house : houses) {
            // 🔍 พยายามหาภาพหลักก่อน
            Optional<HouseImage> mainImage = findMainImageByHouseId(house.getId());

            if (mainImage.isPresent()) {
                houseImages.put(house.getId(), mainImage.get().getFilePath());
            } else {
                // ❗ ถ้าไม่มีรูปหลัก → ใช้รูปแรกในรายการแทน
                List<HouseImage> images = findByHouseId(house.getId());
                if (!images.isEmpty()) {
                    houseImages.put(house.getId(), images.get(0).getFilePath());
                } else {
                    // ❗ ถ้าไม่มีรูปเลย → ใช้รูป default
                    houseImages.put(house.getId(), "/images/default-house.jpg");
                }
            }
        }

        return houseImages;
    }

    /**
     * บันทึกรูปภาพของบ้าน
     */
    public HouseImage save(HouseImage houseImage) {
        return houseImageRepository.save(houseImage);
    }

    /**
     * ดึงรูปภาพของบ้าน (เรียงรูปหลักไว้ก่อน)
     */
    public List<HouseImage> findByHouseId(int houseId) {
        return houseImageRepository.findByHouseIdOrderByIsMainDesc(houseId);
    }

    /**
     * ดึงรูปหลักของบ้าน (isMain = true)
     */
    public Optional<HouseImage> findMainImageByHouseId(int houseId) {
        // ✅ ใช้ Optional แบบปลอดภัย หากไม่เจอจะ return Optional.empty()
        return houseImageRepository.findFirstByHouseIdAndIsMainTrue(houseId);
    }
}
