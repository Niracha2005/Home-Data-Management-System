<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
<title>สร้างประกาศบ้าน - ระบบจัดการข้อมูลบ้าน</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
<link rel="stylesheet" href="<c:url value='/css/createPost.css' />">


</head>
<body>

<div class="container">
    <div class="page-header">
        <h2><i class="fas fa-plus-circle me-2"></i>สร้างประกาศบ้าน</h2>
    </div>

    <a href="javascript:void(0);" class="btn-back" onclick="history.back();">
        <i class="fas fa-arrow-left me-2"></i>กลับ
    </a>

    <c:if test="${not empty error}">
        <div class="message error">
            <i class="fas fa-exclamation-triangle me-2"></i>${error}
        </div>
    </c:if>

    <c:if test="${not empty message}">
        <div class="message success">
            <i class="fas fa-check-circle me-2"></i>${message}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/create" method="post" enctype="multipart/form-data" id="houseForm">

        <div class="form-group">
            <label for="title" class="required">ชื่อเรื่อง:</label>
            <input type="text" id="title" name="title" required placeholder="กรอกชื่อเรื่องประกาศ">
        </div>

        <div class="form-group">
            <label for="type" class="required">ประเภท:</label>
            <select id="type" name="type" required>
                <option value="">-- เลือกประเภท --</option>
                <option value="SALE">🏠 ขาย</option>
                <option value="RENT">🔑 ให้เช่า</option>
            </select>
        </div>
<div class="form-group">
    <label for="category" class="required">หมวดหมู่บ้าน:</label>
    <select id="category" name="category" required>
        <option value="">-- เลือกหมวดหมู่ --</option>
        <c:forEach var="category" items="${categories}">
            <option value="${category.id}">${category.type.displayName}</option>
        </c:forEach>
    </select>
</div>

        <div class="form-group">
            <label for="price" class="required">ราคา (บาท):</label>
            <input type="number" id="price" name="price" required min="0" placeholder="กรอกราคา">
        </div>

        <!-- ส่วนที่อยู่ - จัดเรียงในแถวเดียวกัน -->
        <div class="address-row">
            <div class="form-group">
                <label for="province" class="required">จังหวัด:</label>
                <select id="province" name="province" required>
                    <option value="">-- เลือกจังหวัด --</option>
                    <c:forEach var="p" items="${provinces}">
                        <option value="${p}">${p}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="district" class="required">อำเภอ/เขต:</label>
                <input type="text" id="district" name="district" required placeholder="กรอกอำเภอ/เขต">
            </div>
        </div>

        <div class="address-row">
            <div class="form-group">
                <label for="subdistrict" class="required">ตำบล/แขวง:</label>
                <input type="text" id="subdistrict" name="subdistrict" required placeholder="กรอกตำบล/แขวง">
            </div>

            <div class="form-group">
                <label for="postalCode" class="required">รหัสไปรษณีย์:</label>
                <input type="text" id="postalCode" name="postalCode" required placeholder="กรอกรหัสไปรษณีย์" pattern="[0-9]{5}">
            </div>
        </div>

        <div class="form-group">
            <label for="address" class="required">ที่อยู่ละเอียด:</label>
            <textarea id="address" name="address" required placeholder="กรอกที่อยู่บ้านโดยละเอียด"></textarea>
        </div>

        <!-- รายละเอียดห้อง -->
<!-- ส่วนรายละเอียดห้อง - อัปเดตแล้ว -->
<div class="form-group">
    <h5><i class="fas fa-home me-2"></i>รายละเอียดห้อง</h5>
    
    <div class="address-row">
        <div class="form-group">
            <label for="bedrooms" class="required">จำนวนห้องนอน:</label>
            <input type="number" id="bedrooms" name="bedrooms" required min="1" max="20" placeholder="จำนวนห้องนอน">
        </div>

        <div class="form-group">
            <label for="bathrooms" class="required">จำนวนห้องน้ำ:</label>
            <input type="number" id="bathrooms" name="bathrooms" required min="1" max="10" placeholder="จำนวนห้องน้ำ">
        </div>
    </div>

    <div class="address-row">
        <div class="form-group">
            <label for="areaSize" class="required">พื้นที่ (ตร.ม.):</label>
            <input type="number" id="areaSize" name="areaSize" required min="1" step="0.01" placeholder="พื้นที่ตารางเมตร">
        </div>

        <div class="form-group">
            <label for="parkingSpaces">ที่จอดรถ (คัน):</label>
            <input type="number" id="parkingSpaces" name="parkingSpaces" min="0" max="10" placeholder="จำนวนที่จอดรถ">
        </div>
    </div>
</div>

        <div class="form-group">
            <label for="description" class="required">รายละเอียดบ้าน:</label>
            <textarea id="description" name="description" required placeholder="กรอกรายละเอียดเกี่ยวกับบ้าน..."></textarea>
        </div>

        <!-- ส่วนอัปโหลดรูปภาพ -->
        <div class="upload-section">
            <h5><i class="fas fa-images me-2"></i>อัปโหลดรูปภาพบ้าน</h5>
            
            <!-- รูปภาพหลัก -->
            <div class="form-group">
                <label for="mainImage" class="required">รูปภาพหลัก (ใช้แสดง):</label>
                <input type="file" name="mainImage" id="mainImage" accept="image/*" required>
                <div class="file-upload-info">
                    <i class="fas fa-info-circle me-1"></i>เลือกรูปภาพหลักสำหรับแสดงในรายการ (จำเป็น)
                </div>
            </div>

            <!-- รูปภาพรอง (Thumbnail) -->
            <div class="form-group">
                <label for="thumbnailImage" class="required">รูปภาพรอง (Thumbnail):</label>
                <input type="file" name="thumbnailImage" id="thumbnailImage" accept="image/*" required>
                <div class="file-upload-info">
                    <i class="fas fa-info-circle me-1"></i>เลือกรูปภาพรองสำหรับแสดง thumbnail (จำเป็น)
                </div>
            </div>


            <!-- พรีวิวรูปภาพ -->
            <div class="image-preview" id="imagePreview">
                <!-- พรีวิวจะแสดงที่นี่ -->
            </div>
        </div>

        <button type="submit" class="btn-submit">
            <i class="fas fa-save me-2"></i>บันทึกประกาศ
        </button>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
<!-- เรียกใช้ JS -->
     <script src="<c:url value='/js/createPost.js' />"></script>
</body>
</html>