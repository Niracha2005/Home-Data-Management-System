package com.springboot.repository;

import com.springboot.model.Favorite;
import com.springboot.model.House;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {
    
    boolean existsByUserIdAndHouseId(int userId, int houseId);
    
    Page<Favorite> findByUserIdAndHouse_StatusOrderByCreatedAtDesc(int userId, House.HouseStatus status, Pageable pageable);
    
    long countByHouseId(int houseId);
    
    void deleteByUserIdAndHouseId(int userId, int houseId);
}