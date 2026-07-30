<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>
<title>${house.title}-รายละเอียดบ้าน</title>

<!-- CSRF Token -->
<meta name="_csrf" content="${_csrf.token}" />
<meta name="_csrf_header" content="${_csrf.headerName}" />

<!-- Bootstrap + FontAwesome -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">

<!-- Slick Carousel CSS -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/slick-carousel/1.8.1/slick.min.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/slick-carousel/1.8.1/slick-theme.min.css" />

<link rel="stylesheet" href="<c:url value='/css/houseDetail.css' />">


</head>

<body>
	<div class="container">
		<!-- ปุ่มกลับ -->
		<c:choose>
			<c:when test="${not empty param.redirect}">
				<a href="${param.redirect}" class="btn-back"> <i
					class="fas fa-arrow-left me-2"></i>กลับ
				</a>
			</c:when>
			<c:otherwise>
				<a href="javascript:void(0);" class="btn-back"
					onclick="history.back();"> <i class="fas fa-arrow-left me-2"></i>กลับ
				</a>
			</c:otherwise>
		</c:choose>

		<!-- Header -->
		<div class="page-header">
			<h1>
				<i class="fas fa-home me-2"></i>${house.title}</h1>
		</div>

		<!-- ราคา + Favorite -->
		<div class="house-meta">
			<div class="price">
				<i class="fas fa-tag me-2"></i> ${house.type.displayName} -
				<fmt:formatNumber value="${house.price}" type="currency"
					currencySymbol="฿" />
			</div>
			<button class="favorite-btn ${isFavorite ? 'active' : ''}"
				id="favoriteBtn">
				<i class="fa-solid fa-heart"></i> <span id="favoriteCount">${favoriteCount}</span>
			</button>
		</div>

		<!-- ✅ Gallery -->
		<div class="section">
			<h3>
				<i class="fas fa-images me-2"></i>ภาพบ้าน
			</h3>

			<c:if test="${not empty houseImages}">
				<div class="gallery-main">
					<c:forEach var="img" items="${houseImages}">
						<div>
							<img src="${img.filePath}" alt="House Image" />
						</div>
					</c:forEach>
				</div>

				<div class="gallery-thumbs-container">
					<div class="gallery-thumbs">
						<c:forEach var="img" items="${houseImages}">
							<div>
								<img src="${img.filePath}" alt="Thumbnail" />
							</div>
						</c:forEach>
					</div>
				</div>
			</c:if>

			<c:if test="${empty houseImages}">
				<div class="text-center text-muted p-3">
					<i class="fa-solid fa-image-slash fa-2x mb-2"></i><br>
					ไม่มีภาพสำหรับบ้านหลังนี้
				</div>
			</c:if>
		</div>

		<!-- ที่อยู่ -->
		<div class="address">
			<i class="fas fa-map-marker-alt me-2"></i> ${house.address},
			${house.subDistrict}, ${house.district}, ${house.province},
			${house.postalCode}
		</div>

		<!-- รายละเอียด -->
		<div class="section">
			<h3>
				<i class="fas fa-info-circle me-2"></i>รายละเอียดบ้าน
			</h3>
			<ul class="details-list">
				<li><i class="fas fa-ruler-combined"></i> ขนาดพื้นที่:
					${house.areaSize} ตร.ม.</li>
				<li><i class="fas fa-bed"></i> ห้องนอน: ${house.bedrooms}</li>
				<li><i class="fas fa-bath"></i> ห้องน้ำ: ${house.bathrooms}</li>
				<li><i class="fas fa-car"></i> ที่จอดรถ: ${house.parkingSpaces}</li>
				<li><i class="fas fa-eye"></i> จำนวนการเข้าชม:
					${house.viewCount}</li>
				<li><i class="fas fa-calendar"></i> วันที่สร้าง: <c:choose>
						<c:when test="${createdAtDate != null}">
							<fmt:formatDate value="${createdAtDate}"
								pattern="dd/MM/yyyy HH:mm" />
						</c:when>
						<c:otherwise>ไม่ระบุ</c:otherwise>
					</c:choose></li>
			</ul>
		</div>

		<!-- รายละเอียดเพิ่มเติม -->
		<div class="section">
			<h3>
				<i class="fas fa-file-alt me-2"></i>รายละเอียดเพิ่มเติม
			</h3>
			<p style="line-height: 1.6; color: var(--text-dark);">${house.description}</p>
		</div>

		<!-- เจ้าของบ้าน -->
		<div class="section">
			<h3>
				<i class="fas fa-user me-2"></i>ติดต่อเจ้าของบ้าน / ตัวแทน
			</h3>
			<div class="owner-info">
				<p>
					<i class="fas fa-user-tie me-2"></i> ชื่อ: ${house.user.name}
				</p>
				<p>
					<i class="fas fa-phone me-2"></i> เบอร์โทร:
					${house.user.phoneNumber}
				</p>
				<p>
					<i class="fas fa-envelope me-2"></i> Email: ${house.user.email}
				</p>
			</div>
		</div>

		<!-- ฟอร์มติดต่อ -->
		<div class="section">
			<h3>
				<i class="fas fa-comments me-2"></i>ส่งข้อความถึงเจ้าของบ้าน
			</h3>
			<div class="contact-form">
				<input type="text" id="contactName" placeholder="ชื่อของคุณ"
					value="${currentUser != null ? currentUser.name : ''}" /> <input
					type="text" id="contactPhone" placeholder="เบอร์โทร"
					value="${currentUser != null ? currentUser.phoneNumber : ''}" /> <input
					type="email" id="contactEmail" placeholder="Email"
					value="${currentUser != null ? currentUser.email : ''}" />
				<textarea id="contactMessage" rows="5" maxlength="500"
					placeholder="ข้อความของคุณ (ไม่เกิน 500 ตัวอักษร)"></textarea>

				<button id="sendMessageBtn">
					<i class="fas fa-paper-plane me-2"></i>ส่งข้อความ
				</button>
			</div>
		</div>
	</div>
	<meta name="_csrf" content="${_csrf.token}" />
	<meta name="_csrf_header" content="${_csrf.headerName}" />

	<!-- Scripts ต้องอยู่ล่างสุดก่อนปิด body -->

	<!-- jQuery -->
	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

	<!-- Slick -->
	<script
		src="https://cdnjs.cloudflare.com/ajax/libs/slick-carousel/1.8.1/slick.min.js"></script>

	<!-- Bootstrap -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>

	<!-- SweetAlert2 -->
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

	<!-- CSRF Token -->
	<script>
		const token = document.querySelector('meta[name="_csrf"]')
				.getAttribute('content');
		const header = document.querySelector('meta[name="_csrf_header"]')
				.getAttribute('content');
		const contextPath = '${pageContext.request.contextPath}';
		const houseId = ${house.id};
		console.log('✅ CSRF Token ready:', token);
	</script>

	<!-- houseDetail.js -->
	<script src="<c:url value='/js/houseDetail.js' />"></script>

</body>
</html>