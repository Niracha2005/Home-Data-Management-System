<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html lang="th">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>รายการบ้าน - ระบบจัดการข้อมูลบ้าน</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="<c:url value='/css/listHouses.css' />">

</head>
<body>


	<!-- Navbar -->
	<nav class="topbar navbar navbar-expand-lg">
		<div class="container align-items-center">
			<a class="brand navbar-brand me-3"
				href="${pageContext.request.contextPath}/">MYHOUSE</a>

			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navMain">
				<span class="navbar-toggler-icon"></span>
			</button>

			<div class="collapse navbar-collapse justify-content-end"
				id="navMain">
				<ul class="navbar-nav align-items-lg-center me-auto">
					<li class="nav-item"><a class="nav-link"
						href="${pageContext.request.contextPath}/">หน้าหลัก</a></li>
					<li class="nav-item"><a class="nav-link"
						href="${pageContext.request.contextPath}/listhouses">ดูบ้านทั้งหมด</a></li>
					<li class="nav-item"><a class="nav-link"
						href="${pageContext.request.contextPath}/create">ลงประกาศ</a></li>
					<li class="nav-item"><a class="nav-link"
						href="${pageContext.request.contextPath}/favorites">รายการโปรด</a></li>
				</ul>

				<c:if test="${not empty sessionScope.user}">
					<ul class="navbar-nav">
						<li class="nav-item dropdown"><a
							class="nav-link dropdown-toggle" href="#" role="button"
							data-bs-toggle="dropdown"> <i class="fas fa-user"></i>
								${sessionScope.user.firstName}
						</a>
							<ul class="dropdown-menu">
								<li><a class="dropdown-item"
									href="${pageContext.request.contextPath}/user/profile">โปรไฟล์</a></li>
								<li><a class="dropdown-item"
									href="${pageContext.request.contextPath}/my-listings">จัดการประกาศของฉัน</a></li>
								<li><hr class="dropdown-divider"></li>
								<li><a class="dropdown-item"
									href="${pageContext.request.contextPath}/user/logout">ออกจากระบบ</a></li>
							</ul></li>
					</ul>
				</c:if>
			</div>
		</div>
	</nav>

	<div class="container mt-4">

		<!-- กล่องค้นหา -->
		<div class="search-card page-gap">
			<div class="head">
				<div class="title">
					<i class="fa-solid fa-magnifying-glass me-2"></i>ค้นหาบ้าน
				</div>
			</div>

			<form action="${pageContext.request.contextPath}/listhouses"
				method="get">
				<div class="row g-3">
					<div class="col-md-4">
						<label class="form-label">ประเภท</label> <select name="type"
							class="form-select">
							<option value="" ${empty selectedType ? 'selected' : ''}>ทั้งหมด</option>
							<option value="SALE" ${selectedType == 'SALE' ? 'selected' : ''}>ขาย</option>
							<option value="RENT" ${selectedType == 'RENT' ? 'selected' : ''}>เช่า</option>
						</select>
					</div>

					<div class="col-md-4">
						<label class="form-label">หมวดหมู่</label> <select
							name="categoryId" class="form-select">
							<option value="" ${empty selectedCategoryId ? 'selected' : ''}>ทั้งหมด</option>
							<c:forEach var="cat" items="${categories}">
								<option value="${cat.id}"
									${selectedCategoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
							</c:forEach>
						</select>
					</div>

					<div class="col-md-4">
						<label class="form-label">จังหวัด</label> <select name="province"
							class="form-select">
							<option value="" ${empty selectedProvince ? 'selected' : ''}>ทั้งหมด</option>
							<c:forEach var="prov" items="${provinces}">
								<option value="${prov}"
									${selectedProvince == prov ? 'selected' : ''}>${prov}</option>
							</c:forEach>
						</select>
					</div>
				</div>

				<div class="actions mt-3">
					<button type="submit" class="btn btn-search">
						<i class="fas fa-search me-1"></i> ค้นหา
					</button>
				</div>
			</form>
		</div>


		<!-- รายการบ้านทั้งหมด -->
		<h2 class="section-title">
			<i class="fas fa-list"></i> รายการบ้านทั้งหมด <span
				class="badge bg-primary">${totalHouses}</span>
		</h2>

		<c:choose>
			<c:when test="${not empty houses}">
				<div class="row g-4">
					<!-- แถวละ 3 เมื่อ >=992px -->
					<c:forEach var="house" items="${houses}">
						<div class="col-12 col-md-6 col-lg-4">
							<div class="house-card h-100 d-flex flex-column">
								<img src="${houseImages[house.id]}" alt="${house.title}"
									class="w-100" style="height: 200px; object-fit: cover;">
								<div class="info flex-grow-1 p-3">
									<h3 class="mb-2">
										<c:out value="${house.title}" />
									</h3>

									<p class="price mb-2">
										<c:choose>
											<c:when test="${house.type.name() eq 'SALE'}">
												<fmt:formatNumber value="${house.price}" type="currency"
													currencySymbol="฿" />
											</c:when>
											<c:otherwise>
												<fmt:formatNumber value="${house.price}" type="currency"
													currencySymbol="฿" />/เดือน
                  </c:otherwise>
										</c:choose>
									</p>

									<p class="mb-0">
										<i class="fas fa-map-marker-alt me-1"></i>
										<c:out value="${house.address}" />
										,
										<c:out value="${house.district}" />
										,
										<c:out value="${house.province}" />
									</p>
								</div>

								<div class="p-3 pt-0">
									<a
										href="${pageContext.request.contextPath}/house/detail/${house.id}"
										class="btn-detail w-100"> <i class="fas fa-eye me-1"></i>
										ดูรายละเอียด
									</a>
								</div>
							</div>
						</div>
					</c:forEach>
				</div>

				<!-- Pagination -->
				<c:if test="${totalPages > 1}">
					<div class="pagination">

						<c:if test="${currentPage > 0}">
							<a
								href="?page=${currentPage-1}&size=8
        <c:if test='${not empty selectedType}'>&type=${selectedType}</c:if>
        <c:if test='${not empty selectedCategoryId}'>&categoryId=${selectedCategoryId}</c:if>
        <c:if test='${not empty selectedProvince}'>&province=${selectedProvince}</c:if>">
								<i class="fas fa-chevron-left"></i> ก่อนหน้า
							</a>
						</c:if>

						<c:forEach begin="0" end="${totalPages-1}" var="i">
							<a
								href="?page=${i}&size=8
        <c:if test='${not empty selectedType}'>&type=${selectedType}</c:if>
        <c:if test='${not empty selectedCategoryId}'>&categoryId=${selectedCategoryId}</c:if>
        <c:if test='${not empty selectedProvince}'>&province=${selectedProvince}</c:if>"
								class="${i == currentPage ? 'active' : ''}"> ${i + 1} </a>
						</c:forEach>

						<c:if test="${currentPage < totalPages-1}">
							<a
								href="?page=${currentPage+1}&size=8
        <c:if test='${not empty selectedType}'>&type=${selectedType}</c:if>
        <c:if test='${not empty selectedCategoryId}'>&categoryId=${selectedCategoryId}</c:if>
        <c:if test='${not empty selectedProvince}'>&province=${selectedProvince}</c:if>">
								ถัดไป <i class="fas fa-chevron-right"></i>
							</a>
						</c:if>

					</div>
				</c:if>
			</c:when>
			<c:otherwise>
				<div class="no-results">
					<i class="fas fa-search"></i>
					<h3>ไม่พบรายการบ้าน</h3>
					<p>
						ลองปรับเงื่อนไขการค้นหาใหม่ หรือ <a
							href="${pageContext.request.contextPath}/listhouses">ดูทั้งหมด</a>
					</p>
				</div>
			</c:otherwise>
		</c:choose>
	</div>
	<footer class="footer-cream">
		<div class="container text-center">
			<p class="mb-0">&copy; 2025 ระบบจัดการข้อมูลบ้าน</p>
		</div>
	</footer>


	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>