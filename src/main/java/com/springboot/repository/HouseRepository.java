package com.springboot.repository;

import com.springboot.model.House;
import com.springboot.model.House.HouseStatus;
import com.springboot.model.House.HouseType;
import com.springboot.model.User;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HouseRepository extends JpaRepository<House, Integer> {

    // =================== สำหรับหน้าเว็บผู้ใช้ ===================

    /** หาบ้านตามสถานะ */
    Page<House> findByStatus(HouseStatus status, Pageable pageable);

    /** หาบ้านตามประเภทและสถานะ */
    Page<House> findByTypeAndStatus(HouseType type, HouseStatus status, Pageable pageable);

    /** หาบ้านเรียงตามวันที่สร้าง (ใหม่สุด) */
    Page<House> findByStatusOrderByCreatedAtDesc(HouseStatus status, Pageable pageable);

    /** หาบ้านตามจังหวัดและสถานะ */
    Page<House> findByProvinceAndStatus(String province, HouseStatus status, Pageable pageable);

    /** หาบ้านที่แนะนำ (Featured) */
    Page<House> findByFeaturedTrueAndStatus(HouseStatus status, Pageable pageable);

    /** ค้นหาบ้านด้วยเงื่อนไขหลายตัว */
    @Query("SELECT h FROM House h WHERE "
            + "(:status IS NULL OR h.status = :status) AND "
            + "(:type IS NULL OR h.type = :type) AND "
            + "(:province IS NULL OR h.province = :province) AND "
            + "(:district IS NULL OR h.district = :district) AND "
            + "(:minPrice IS NULL OR h.price >= :minPrice) AND "
            + "(:maxPrice IS NULL OR h.price <= :maxPrice) AND "
            + "(:minBedrooms IS NULL OR h.bedrooms >= :minBedrooms) AND "
            + "(:maxBedrooms IS NULL OR h.bedrooms <= :maxBedrooms) AND "
            + "(:minArea IS NULL OR h.areaSize >= :minArea) AND "
            + "(:maxArea IS NULL OR h.areaSize <= :maxArea) AND "
            + "(:categoryId IS NULL OR h.category.id = :categoryId)")
    Page<House> findHousesWithFilters(
            @Param("status") HouseStatus status,
            @Param("type") HouseType type,
            @Param("province") String province,
            @Param("district") String district,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice,
            @Param("minBedrooms") Integer minBedrooms,
            @Param("maxBedrooms") Integer maxBedrooms,
            @Param("minArea") Double minArea,
            @Param("maxArea") Double maxArea,
            @Param("categoryId") Integer categoryId,
            Pageable pageable);

    /** หาบ้านตามเจ้าของ */
    @Query("SELECT h FROM House h WHERE h.user = :user")
    List<House> findByUser(@Param("user") User user);

    /** ดึงบ้านล่าสุด 10 หลัง */
    List<House> findTop10ByStatusOrderByCreatedAtDesc(HouseStatus status);

    // =================== สำหรับ Admin ===================

    /** นับจำนวนบ้านทั้งหมด */
    long count();

    /** นับจำนวนบ้านตามสถานะ */
    long countByStatus(HouseStatus status);

    /** นับจำนวนบ้านตามประเภท SALE/RENT */
    long countByType(HouseType type);

    /** นับจำนวนบ้านของผู้ใช้ */
    @Query("SELECT COUNT(h) FROM House h WHERE h.user.id = :userId")
    long countByUserId(@Param("userId") int userId);

    /** นับจำนวนบ้านของผู้ใช้ตามสถานะ */
    @Query("SELECT COUNT(h) FROM House h WHERE h.user.id = :userId AND h.status = :status")
    long countByUserIdAndStatus(@Param("userId") int userId, @Param("status") HouseStatus status);

    /** นับจำนวนบ้านที่สร้างหลังจากวันที่กำหนด */
    long countByCreatedAtAfter(LocalDateTime dateTime);
}
