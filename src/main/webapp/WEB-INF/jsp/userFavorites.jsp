<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="th">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>รายการโปรด - ระบบจัดการข้อมูลบ้าน</title>
<!-- Bootstrap & FontAwesome -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">
<!-- SweetAlert2 -->
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

<link rel="stylesheet" href="<c:url value='/css/favorites.css' />">

</head>
<body>

	<div class="container">
		<!-- Page Header -->
		<div class="page-header">
			<h1 class="page-title">
				<i class="fas fa-heart"></i>รายการโปรดของฉัน
			</h1>
			<a href="javascript:void(0);" class="btn btn-back"
				onclick="history.back();"> <i class="fas fa-arrow-left me-2"></i>กลับ
			</a>
		</div>

		<!-- Stats Section -->
		<div class="row mb-4">
			<div class="col-md-4">
				<div class="stats-card">
					<div class="stats-number">${totalFavorites}</div>
					<div class="stats-label">รายการทั้งหมด</div>
				</div>
			</div>
			<div class="col-md-4">
				<div class="stats-card">
					<div class="stats-number">
						<c:set var="availableCount" value="0" />
						<c:forEach items="${favoriteHouses}" var="house">
							<c:if test="${house.status.name() == 'AVAILABLE'}">
								<c:set var="availableCount" value="${availableCount + 1}" />
							</c:if>
						</c:forEach>
						${availableCount}
					</div>
					<div class="stats-label">พร้อมขาย/เช่า</div>
				</div>
			</div>
			<div class="col-md-4">
				<div class="stats-card">
					<div class="stats-number">
						<fmt:formatNumber
							value="${totalFavorites > 0 ? availableCount * 100 / totalFavorites : 0}"
							pattern="#.##" />
						%
					</div>
					<div class="stats-label">พร้อมทำธุรกรรม</div>
				</div>
			</div>
		</div>

		<!-- Favorites Grid -->
		<c:if test="${not empty favoriteHouses}">
			<div class="row">
				<c:forEach items="${favoriteHouses}" var="house">
					<div class="col-lg-4 col-md-6 mb-4">
						<div class="card favorite-card h-100">
							<div class="position-relative">
								<img
									src="${pageContext.request.contextPath}${favoriteHouseImages[house.id]}"
									class="property-image" alt="${house.title}"
									onerror="this.src='${pageContext.request.contextPath}/images/default-house.jpg'">
								<span
									class="status-badge status-${house.status.name().toLowerCase()}">
									<i
									class="fas fa-${house.status.name() == 'AVAILABLE' ? 'check-circle' : house.status.name() == 'SOLD' ? 'times-circle' : 'clock'} me-1"></i>
									${house.status.displayName}
								</span>
								<button class="btn btn-remove"
									onclick="removeFavorite(${house.id})" title="ลบจากรายการโปรด">
									<i class="fas fa-times"></i>
								</button>
							</div>
							<div class="card-body d-flex flex-column">
								<h5 class="card-title mb-2">${house.title}</h5>
								<p class="card-text text-muted small mb-2">
									<i class="fas fa-map-marker-alt text-primary"></i>
									${house.address}, ${house.district}, ${house.province}
								</p>

								<div class="property-features">
									<div class="feature-item">
										<i class="fas fa-bed"></i><br> <small>${house.bedrooms != null ? house.bedrooms : 'N/A'}
											ห้อง</small>
									</div>
									<div class="feature-item">
										<i class="fas fa-bath"></i><br> <small>${house.bathrooms != null ? house.bathrooms : 'N/A'}
											ห้อง</small>
									</div>
									<div class="feature-item">
										<i class="fas fa-expand-arrows-alt"></i><br> <small>${house.areaSize != null ? house.areaSize : 'N/A'}
											ตร.ม.</small>
									</div>
									<div class="feature-item">
										<i class="fas fa-car"></i><br> <small>${house.parkingSpaces != null ? house.parkingSpaces : 'N/A'}
											คัน</small>
									</div>
								</div>

								<div class="mt-auto">
									<div class="price-tag mb-3 text-center">
										<fmt:formatNumber value="${house.price}" type="currency"
											currencySymbol="฿" pattern="#,##0" />
										<c:if test="${house.type == 'RENT'}"> / เดือน</c:if>
									</div>
									<div class="d-flex justify-content-between align-items-center">
										<small class="text-muted"> <i
											class="fas fa-eye text-primary"></i> ${house.viewCount} ครั้ง
										</small> <a
											href="${pageContext.request.contextPath}/house/detail/${house.id}"
											class="btn btn-primary btn-sm"> <i
											class="fas fa-search me-1"></i>ดูรายละเอียด
										</a>
									</div>
								</div>
							</div>
						</div>
					</div>
				</c:forEach>
			</div>

			<!-- Pagination -->
			<c:if test="${totalPages > 1}">
				<nav aria-label="การแบ่งหน้า">
					<ul class="pagination justify-content-center">
						<c:if test="${currentPage > 0}">
							<li class="page-item"><a class="page-link"
								href="?page=${currentPage - 1}"> <i
									class="fas fa-chevron-left me-1"></i>ก่อนหน้า
							</a></li>
						</c:if>
						<c:forEach begin="0" end="${totalPages - 1}" var="page">
							<li class="page-item ${page == currentPage ? 'active' : ''}">
								<a class="page-link" href="?page=${page}">${page + 1}</a>
							</li>
						</c:forEach>
						<c:if test="${currentPage < totalPages - 1}">
							<li class="page-item"><a class="page-link"
								href="?page=${currentPage + 1}"> ถัดไป<i
									class="fas fa-chevron-right ms-1"></i>
							</a></li>
						</c:if>
					</ul>
				</nav>
			</c:if>
		</c:if>

		<!-- Empty State -->
		<c:if test="${empty favoriteHouses}">
			<div class="empty-state">
				<i class="fas fa-heart-broken"></i>
				<h3>ยังไม่มีรายการโปรด</h3>
				<p class="mb-4">คุณยังไม่ได้บันทึกบ้านไว้ในรายการโปรด</p>
				<a href="${pageContext.request.contextPath}/listhouses"
					class="btn btn-primary btn-lg"> <i class="fas fa-search me-2"></i>ค้นหาบ้าน
				</a>
			</div>
		</c:if>
	</div>

	<!-- Footer -->
	<footer class="footer">
		<div class="container">
			<p class="mb-0">&copy; 2024 ระบบจัดการข้อมูลบ้าน. สงวนลิขสิทธิ์.</p>
		</div>
	</footer>

	<!-- Scripts -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
	
	<script>
    const contextPath = '${pageContext.request.contextPath}';
</script>
<script src="<c:url value='/js/favorites.js' />"></script>

</body>
</html>