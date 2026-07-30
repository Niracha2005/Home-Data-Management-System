<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html lang="th">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>หน้าหลัก - ระบบจัดการข้อมูลบ้าน</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="<c:url value='/css/home.css' />">

</head>
<body>
<!-- ================= Navbar ================= -->
<nav class="topbar navbar navbar-expand-lg">
  <div class="container align-items-center">
    <a class="brand navbar-brand me-3" href="${pageContext.request.contextPath}/">MYHOUSE</a>
 
    <!-- ปุ่มเปิดแผงค้นหา -->
    <button id="openSearchPanel" class="btn btn-outline-dark nav-search-trigger me-auto me-lg-3">
      <i class="fa-solid fa-magnifying-glass"></i> ค้นหา
    </button>
 
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navMain" aria-controls="navMain" aria-expanded="false">
      <span class="navbar-toggler-icon"></span>
    </button>
 
    <div class="collapse navbar-collapse justify-content-end" id="navMain">
      <ul class="navbar-nav align-items-lg-center">
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/">หน้าหลัก</a></li>
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/listhouses">ดูบ้านทั้งหมด</a></li>
 
        <c:if test="${not empty sessionScope.user}">
          <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/create">ลงประกาศ</a></li>
          <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/favorites">รายการโปรด</a></li>
          <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
              <i class="fas fa-user"></i> ${sessionScope.user.firstName}
            </a>
            <ul class="dropdown-menu">
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/user/profile">โปรไฟล์</a></li>
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/my-listings">จัดการประกาศของฉัน</a></li>
              <li><hr class="dropdown-divider"></li>
              <li><a class="dropdown-item" href="${pageContext.request.contextPath}/user/logout">ออกจากระบบ</a></li>
            </ul>
          </li>
        </c:if>
 
        <c:if test="${empty sessionScope.user}">
          <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
              <i class="fas fa-sign-in-alt"></i> เข้าสู่ระบบ
            </a>
            <ul class="dropdown-menu">
              <li><a class="dropdown-item user-option" href="${pageContext.request.contextPath}/user/login">
                <i class="fas fa-user"></i> เข้าสู่ระบบ (User)</a></li>
              <li><a class="dropdown-item admin-option" href="${pageContext.request.contextPath}/admin/login">
                <i class="fas fa-user-shield"></i> เข้าสู่ระบบ (Admin)</a></li>
            </ul>
          </li>
          <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/user/register">สมัครสมาชิก</a></li>
        </c:if>
      </ul>
    </div>
  </div>
</nav>
 
<!-- ================= Search Panel ================= -->
<div id="searchBackdrop" class="search-backdrop"></div>
 
<div id="searchPanel" class="search-panel" aria-hidden="true">
  <div class="search-card">
    <div class="head">
      <div class="title"><i class="fa-solid fa-magnifying-glass me-2"></i>ค้นหาบ้าน</div>
      <button id="closeSearchPanel" class="btn-close" type="button" aria-label="Close">
        <i class="fa-solid fa-xmark"></i>
      </button>
    </div>
 
    <form action="${pageContext.request.contextPath}/home" method="get" id="megaSearchForm">
      <div class="row g-3">
        <div class="col-md-4">
          <label class="form-label">ประเภท</label>
          <select name="type" class="form-select form-select-sm">
            <option value="" ${empty selectedType ? 'selected' : ''}>ทั้งหมด</option>
            <option value="SALE" ${selectedType == 'SALE' ? 'selected' : ''}>ขาย</option>
            <option value="RENT" ${selectedType == 'RENT' ? 'selected' : ''}>เช่า</option>
          </select>
        </div>
        <div class="col-md-4">
          <label class="form-label">หมวดหมู่</label>
          <select name="categoryId" class="form-select form-select-sm">
            <option value="" ${empty selectedCategoryId ? 'selected' : ''}>ทั้งหมด</option>
            <c:forEach var="cat" items="${categories}">
              <option value="${cat.id}" ${selectedCategoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
            </c:forEach>
          </select>
        </div>
        <div class="col-md-4">
          <label class="form-label">จังหวัด</label>
          <select name="province" class="form-select form-select-sm">
            <option value="" ${empty selectedProvince ? 'selected' : ''}>ทั้งหมด</option>
            <c:forEach var="prov" items="${provinces}">
              <option value="${prov}" ${selectedProvince == prov ? 'selected' : ''}>${prov}</option>
            </c:forEach>
          </select>
        </div>
      </div>
 
      <div class="actions">
        <button type="button" id="cancelSearchPanel" class="btn btn-cancel">ยกเลิก</button>
        <c:choose>
          <c:when test="${empty sessionScope.user}">
            <button type="button" class="btn btn-search" onclick="alert('กรุณาเข้าสู่ระบบก่อนค้นหาบ้าน');">ค้นหา</button>
          </c:when>
          <c:otherwise>
            <button type="submit" class="btn btn-search">ค้นหา</button>
          </c:otherwise>
        </c:choose>
      </div>
    </form>
  </div>
</div>
 
 <!-- Search Results -->
<c:if test="${not empty searchResults}">
<div class="search-results-wrapper">
  <div class="search-results-header">
    <h2 class="section-title"><i class="fas fa-search"></i> ผลการค้นหา</h2>
    <button class="close-search-results" onclick="document.querySelector('.search-results-wrapper').style.display='none';" title="ปิดผลการค้นหา">
      <i class="fas fa-times"></i>
    </button>
  </div>
  <div class="row mb-4">
    <c:forEach var="house" items="${searchResults}">
      <div class="col-md-3 mb-3">
        <div class="card h-100 shadow-sm">
          <img src="${houseImages[house.id]}" class="card-img-top" alt="${house.title}">
          <div class="card-body">
            <h5 class="card-title">${house.title}</h5>
            <p class="card-text text-muted small">${house.address}</p>
            <p class="card-text fw-bold text-danger">
              <c:choose>
                <c:when test="${house.type.name() eq 'SALE'}">
                  <fmt:formatNumber value="${house.price}" type="currency" currencySymbol="฿"/>
                </c:when>
                <c:otherwise>
                  <fmt:formatNumber value="${house.price}" type="currency" currencySymbol="฿"/>/เดือน
                </c:otherwise>
              </c:choose>
            </p>
            <c:choose>
              <c:when test="${not empty sessionScope.user}">
                <a href="${pageContext.request.contextPath}/house/detail/${house.id}" class="btn btn-sm btn-outline-primary w-100">ดูรายละเอียด</a>
              </c:when>
              <c:otherwise>
                <a href="${pageContext.request.contextPath}/user/login" class="btn btn-sm btn-outline-primary w-100" onclick="alert('กรุณาเข้าสู่ระบบก่อนดูรายละเอียดบ้าน');">ดูรายละเอียด</a>
              </c:otherwise>
            </c:choose>
          </div>
        </div>
      </div>
    </c:forEach>
  </div>
</div>
</c:if>
<!-- ================= Hero ================= -->
<section class="hero-sansa">
  <div class="hero-inner">
    <div class="hero-pin">
      <div class="sansa-title">MY HOUSE</div>
      <div class="sansa-sub">Buy–rent in various styles in your area</div>
      <h2 class="display-5 fw-semibold mb-4 hero-text">Live a premium lifestyle</h2>
      <a href="#search" class="btn-cta">Show House Visit</a>
    </div>
  </div>
</section>
 
<!-- ================= Content ================= -->
<div class="container" id="search">
 
 
 
  <!-- Featured Houses -->
  <c:if test="${not empty featuredHouses}">
    <h2 class="section-title"><i class="fas fa-star"></i> บ้านแนะนำ</h2>
    <div id="featuredCarousel" class="carousel slide mb-5" data-bs-ride="carousel" data-bs-interval="3000">
      <div class="carousel-inner">
        <c:forEach var="house" items="${featuredHouses}" varStatus="status">
          <div class="carousel-item <c:if test='${status.first}'>active</c:if>">
            <img src="${featuredHouseImages[house.id]}" class="d-block w-100" alt="${house.title}">
            <div class="carousel-caption">
              <h3>${house.title}</h3>
              <p>
                ${house.address} -
                <c:choose>
                  <c:when test="${house.type.name() eq 'SALE'}">
                    <fmt:formatNumber value="${house.price}" type="currency" currencySymbol="฿"/>
                  </c:when>
                  <c:otherwise>
                    <fmt:formatNumber value="${house.price}" type="currency" currencySymbol="฿"/>/เดือน
                  </c:otherwise>
                </c:choose>
              </p>
              <c:choose>
                <c:when test="${not empty sessionScope.user}">
                  <a href="${pageContext.request.contextPath}/house/detail/${house.id}" class="btn btn-sm btn-outline-primary w-100">ดูรายละเอียด</a>
                </c:when>
                <c:otherwise>
                  <a href="${pageContext.request.contextPath}/user/login" class="btn btn-sm btn-outline-primary w-100" onclick="alert('กรุณาเข้าสู่ระบบก่อนดูรายละเอียดบ้าน');">ดูรายละเอียด</a>
                </c:otherwise>
              </c:choose>
            </div>
          </div>
        </c:forEach>
      </div>
      <button class="carousel-control-prev" type="button" data-bs-target="#featuredCarousel" data-bs-slide="prev">
        <span class="carousel-control-prev-icon"></span><span class="visually-hidden">Previous</span>
      </button>
      <button class="carousel-control-next" type="button" data-bs-target="#featuredCarousel" data-bs-slide="next">
        <span class="carousel-control-next-icon"></span><span class="visually-hidden">Next</span>
      </button>
    </div>
  </c:if>
 
		<!-- บ้านล่าสุด -->
<c:if test="${not empty latestHouses}">
<div class="latest-houses-wrapper">
  <h2 class="section-title mb-4">
    <i class="fas fa-clock"></i> บ้านล่าสุด
  </h2>
  <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 mb-0">
    <c:forEach var="house" items="${latestHouses}">
      <div class="col mb-4">
        <div class="card shadow-sm border-0 h-100">
          <img src="${latestHouseImages[house.id]}" class="card-img-top" alt="${house.title}">
          <div class="card-body p-4">
            <h5 class="card-title fs-5 fw-bold">${house.title}</h5>
            <p class="card-text text-muted small">${house.address}</p>
            <p class="card-text fw-bold text-danger">
              <c:choose>
                <c:when test="${house.type.name() eq 'SALE'}">
                  <fmt:formatNumber value="${house.price}" type="currency" currencySymbol="฿" />
                </c:when>
                <c:otherwise>
                  <fmt:formatNumber value="${house.price}" type="currency" currencySymbol="฿" />/เดือน
                </c:otherwise>
              </c:choose>
            </p>
            <a href="${pageContext.request.contextPath}/house/detail/${house.id}" class="btn btn-sm btn-outline-primary w-100">ดูรายละเอียด</a>
          </div>
        </div>
      </div>
    </c:forEach>
  </div>
</div>
</c:if>

 
  <!-- View All -->
  <div class="text-center mb-5">
    <c:choose>
      <c:when test="${not empty sessionScope.user}">
        <a href="${pageContext.request.contextPath}/listhouses" class="view-all-btn">
          <i class="fas fa-th-large me-2"></i> ดูบ้านทั้งหมด
        </a>
      </c:when>
      <c:otherwise>
        <a href="${pageContext.request.contextPath}/user/login" class="view-all-btn"
           onclick="alert('กรุณาเข้าสู่ระบบก่อนดูรายการบ้านทั้งหมด');">
          <i class="fas fa-th-large me-2"></i> ดูบ้านทั้งหมด
        </a>
      </c:otherwise>
    </c:choose>
  </div>
</div>
 
<<!-- ================= Footer ================= -->
<footer class="footer-cream">
  <div class="container py-5">
    <div class="row g-4">
      
      <!-- Column 1: About -->
      <div class="col-lg-3 col-md-6">
        <h5 class="footer-heading mb-3">
          <i class="fas fa-home me-2"></i>เกี่ยวกับเรา
        </h5>
        <p class="footer-text mb-3">
          MYHOUSE แพลตฟอร์มซื้อ-ขาย-เช่าอสังหาริมทรัพย์ออนไลน์ที่ครบวงจร
          พร้อมให้บริการคุณด้วยความมืออาชีพ
        </p>
        <div class="social-links">
          <a href="#" class="social-icon"><i class="fab fa-facebook-f"></i></a>
          <a href="#" class="social-icon"><i class="fab fa-twitter"></i></a>
          <a href="#" class="social-icon"><i class="fab fa-instagram"></i></a>
          <a href="#" class="social-icon"><i class="fab fa-line"></i></a>
        </div>
      </div>
 
      <!-- Column 2: Quick Links -->
      <div class="col-lg-3 col-md-6">
        <h5 class="footer-heading mb-3">
          <i class="fas fa-link me-2"></i>ลิงก์ด่วน
        </h5>
        <ul class="footer-links">
          <li><a href="${pageContext.request.contextPath}/"><i class="fas fa-chevron-right me-2"></i>หน้าหลัก</a></li>
          <li><a href="${pageContext.request.contextPath}/listhouses"><i class="fas fa-chevron-right me-2"></i>ดูบ้านทั้งหมด</a></li>
          <li><a href="${pageContext.request.contextPath}/create"><i class="fas fa-chevron-right me-2"></i>ลงประกาศ</a></li>
          <li><a href="${pageContext.request.contextPath}/favorites"><i class="fas fa-chevron-right me-2"></i>รายการโปรด</a></li>
          <li><a href="#"><i class="fas fa-chevron-right me-2"></i>เกี่ยวกับเรา</a></li>
        </ul>
      </div>
 
      <!-- Column 3: Property Types -->
      <div class="col-lg-3 col-md-6">
        <h5 class="footer-heading mb-3">
          <i class="fas fa-building me-2"></i>ประเภททรัพย์สิน
        </h5>
        <ul class="footer-links">
          <li><a href="#"><i class="fas fa-chevron-right me-2"></i>บ้านเดี่ยว</a></li>
          <li><a href="#"><i class="fas fa-chevron-right me-2"></i>บ้านแฝด</a></li>
          <li><a href="#"><i class="fas fa-chevron-right me-2"></i>ทาวน์เฮ้าส์</a></li>
          <li><a href="#"><i class="fas fa-chevron-right me-2"></i>คอนโดมิเนียม</a></li>
          
        </ul>
      </div>
 
      <!-- Column 4: Contact -->
      <div class="col-lg-3 col-md-6">
        <h5 class="footer-heading mb-3">
          <i class="fas fa-phone-alt me-2"></i>ติดต่อเรา
        </h5>
        <ul class="footer-contact">
          <li>
            <i class="fas fa-map-marker-alt me-2"></i>
            <span>123 ถ.สุขุมวิท แขวงคลองเตย<br>กรุงเทพฯ 10110</span>
          </li>
          <li>
            <i class="fas fa-phone me-2"></i>
            <span>02-123-4567</span>
          </li>
          <li>
            <i class="fas fa-envelope me-2"></i>
            <span>contact@myhouse.com</span>
          </li>
          <li>
            <i class="fas fa-clock me-2"></i>
            <span>จันทร์-ศุกร์ 9:00-18:00</span>
          </li>
        </ul>
      </div>
 
    </div>
 
    <!-- Divider -->
    <hr class="footer-divider my-4">
 
    <!-- Bottom Row -->
    <div class="row align-items-center">
      <div class="col-md-6 text-center text-md-start mb-3 mb-md-0">
        <p class="footer-copyright mb-0">
          &copy; 2025 MYHOUSE. สงวนลิขสิทธิ์ |
          <a href="#" class="footer-bottom-link">นโยบายความเป็นส่วนตัว</a> |
          <a href="#" class="footer-bottom-link">เงื่อนไขการใช้งาน</a>
        </p>
      </div>
      <div class="col-md-6 text-center text-md-end">
        <div class="payment-methods">
          <span class="me-2">ช่องทางการชำระเงิน:</span>
          <i class="fab fa-cc-visa payment-icon"></i>
          <i class="fab fa-cc-mastercard payment-icon"></i>
          <i class="fas fa-mobile-alt payment-icon"></i>
          <i class="fas fa-university payment-icon"></i>
        </div>
      </div>
    </div>
  </div>
</footer>
 
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
<!-- เรียกใช้ JS -->
     <script src="<c:url value='/js/home.js' />"></script>
</body>
</html>