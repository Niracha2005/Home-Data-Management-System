package com.springboot.service;

import com.springboot.model.Favorite;
import com.springboot.model.House;
import com.springboot.model.User;
import com.springboot.repository.FavoriteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private HouseService houseService;

    @Autowired
    private UserService userService;

    // สลับสถานะรายการโปรด (toggle)
    public boolean toggleFavorite(int userId, int houseId) {
        if (favoriteRepository.existsByUserIdAndHouseId(userId, houseId)) {
            favoriteRepository.deleteByUserIdAndHouseId(userId, houseId);
            return false; // ลบออก
        } else {
            // เพิ่มบ้านในรายการโปรด
            User user = userService.findUserById(userId);
            Optional<House> house = houseService.findById(houseId);
            
            if (house.isPresent()) {
                Favorite favorite = new Favorite(user, house.get());
                favoriteRepository.save(favorite);
            }
            return true; // เพิ่มเข้า
        }
    }

    // ตรวจสอบว่าเป็นรายการโปรดหรือไม่
    public boolean isFavorite(int userId, int houseId) {
        return favoriteRepository.existsByUserIdAndHouseId(userId, houseId);
    }

    // หารายการโปรดของผู้ใช้ (เฉพาะบ้านที่อนุมัติแล้ว)
    public Page<Favorite> getUserFavorites(int userId, House.HouseStatus status, Pageable pageable) {
        return favoriteRepository.findByUserIdAndHouse_StatusOrderByCreatedAtDesc(userId, status, pageable);
    }

    // นับจำนวนคนที่เพิ่มบ้านนี้ในรายการโปรด
    public long countHouseFavorites(int houseId) {
        return favoriteRepository.countByHouseId(houseId);
    }
}