<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html lang="th">
<head>
<meta charset="UTF-8">
<title>จัดการประกาศของฉัน - ระบบจัดการข้อมูลบ้าน</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
	
<link rel="stylesheet" href="<c:url value='/css/myListings.css' />">

 
</head>
<body>
	<div class="container">
		<!-- Page Header -->
		<div class="page-header">
			<h1 class="page-title">
				<i class="fas fa-list-alt"></i>ประกาศของฉัน
			</h1>
			<a href="/create" class="btn btn-primary"> <i
				class="fas fa-plus me-2"></i>สร้างประกาศใหม่
			</a>
		</div>

		<!-- แสดงข้อความ success/error -->
		<c:if test="${param.success != null}">
			<div class="alert alert-success alert-dismissible fade show"
				role="alert">
				<i class="fas fa-check-circle me-2"></i> ${param.success}
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			</div>
		</c:if>

		<c:if test="${param.error != null}">
			<div class="alert alert-danger alert-dismissible fade show"
				role="alert">
				<i class="fas fa-exclamation-triangle me-2"></i> ${param.error}
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			</div>
		</c:if>

		<c:choose>
			<c:when test="${empty houses}">
				<div class="alert alert-info">
					<div class="text-center py-4">
						<i class="fas fa-home fa-3x mb-3 text-primary"></i>
						<h4 class="mb-3">ยังไม่มีประกาศ</h4>
						<p class="mb-4">คุณยังไม่ได้สร้างประกาศใดๆ</p>
						<a href="/create" class="btn btn-primary"> <i
							class="fas fa-plus me-2"></i>สร้างประกาศแรกของคุณ
						</a>
					</div>
				</div>
			</c:when>
			<c:otherwise>
				<div class="table-container">
					<div class="table-responsive">
						<table class="table table-bordered table-striped table-hover">
							<thead class="table-dark">
								<tr>
									<th width="120" class="text-center"><i
										class="fas fa-image me-2"></i>รูปหลัก</th>
									<th><i class="fas fa-heading me-2"></i>ชื่อเรื่อง</th>
									<th width="100" class="text-center"><i
										class="fas fa-tag me-2"></i>ประเภท</th>
									<th width="120" class="text-center"><i
										class="fas fa-money-bill me-2"></i>ราคา</th>
									<th width="120" class="text-center"><i
										class="fas fa-circle me-2"></i>สถานะ</th>
									<th width="100" class="text-center"><i
										class="fas fa-eye me-2"></i>จำนวนดู</th>
									<th width="150" class="text-center"><i
										class="fas fa-cogs me-2"></i>จัดการ</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="house" items="${houses}">
									<tr>
										<td class="text-center">
											<c:choose>
												<c:when test="${not empty houseImagesDetail[house.id]}">
													<img src="${houseImagesDetail[house.id]}" alt="รูปหลัก"
														class="img-thumbnail rounded"
														style="width: 80px; height: 60px; object-fit: cover;"
														onerror="this.style.display='none'">
												</c:when>
												<c:otherwise>
													<div class="bg-light d-flex align-items-center justify-content-center rounded"
														style="width: 80px; height: 60px;">
														<i class="fas fa-image text-muted"></i>
													</div>
												</c:otherwise>
											</c:choose>
										</td>

										<td><strong>${house.title}</strong> <br> <small
											class="text-muted"> <i
												class="fas fa-map-marker-alt me-1"></i>${house.address}
										</small></td>

										<td class="text-center"><span
											class="badge ${house.type == 'SALE' ? 'bg-success' : 'bg-info'}">
												<i
												class="fas ${house.type == 'SALE' ? 'fa-tag' : 'fa-home'} me-1"></i>
												${house.type == 'SALE' ? 'ขาย' : 'เช่า'}
										</span></td>

										<td class="text-center fw-bold text-primary"><fmt:formatNumber
												value="${house.price}" type="currency" currencySymbol="฿"
												groupingUsed="true" /></td>

										<td class="text-center"><c:choose>
												<c:when test="${house.status == 'PENDING'}">
													<span class="badge bg-warning"> <i
														class="fas fa-clock me-1"></i>รออนุมัติ
													</span>
												</c:when>
												<c:when test="${house.status == 'APPROVED'}">
													<span class="badge bg-success"> <i
														class="fas fa-check me-1"></i>อนุมัติแล้ว
													</span>
												</c:when>
												<c:when test="${house.status == 'REJECTED'}">
													<span class="badge bg-danger"> <i
														class="fas fa-times me-1"></i>ปฏิเสธ
													</span>
												</c:when>
												<c:when test="${house.status == 'SOLD'}">
													<span class="badge bg-dark"> <i
														class="fas fa-check-double me-1"></i>ขายแล้ว
													</span>
												</c:when>
												<c:when test="${house.status == 'RENTED'}">
													<span class="badge bg-secondary"> <i
														class="fas fa-check-double me-1"></i>เช่าแล้ว
													</span>
												</c:when>
											</c:choose></td>

										<td class="text-center"><span class="badge bg-light">
												<i class="fas fa-eye me-1"></i>${house.viewCount}
										</span></td>

										<td>
											<div class="btn-group-vertical btn-group-sm w-100"
												role="group">
												<!-- ปุ่มดู -->
												<a href="/house/detail/${house.id}"
													class="btn btn-outline-primary btn-sm" target="_blank">
													<i class="fas fa-eye me-1"></i>ดู
												</a>

												<!-- ปุ่มเปลี่ยนสถานะ (เฉพาะเมื่อ APPROVED) -->
												<c:if test="${house.status == 'APPROVED'}">
													<div class="dropdown w-100">
														<button class="btn btn-outline-warning btn-sm w-100 dropdown-toggle" 
															type="button" id="statusDropdown${house.id}" 
															data-bs-toggle="dropdown" aria-expanded="false">
															<i class="fas fa-check-double me-1"></i>เปลี่ยนสถานะ
														</button>
														<ul class="dropdown-menu w-100" aria-labelledby="statusDropdown${house.id}">
															<c:if test="${house.type == 'RENT'}">
																<li>
																	<form method="post" action="/house/update-status/${house.id}" style="display: inline;">
																		<input type="hidden" name="status" value="RENTED">
																		<button type="submit" class="dropdown-item" onclick="return confirm('เปลี่ยนเป็น เช่าแล้ว?')">
																			<i class="fas fa-check me-1"></i>เช่าแล้ว
																		</button>
																	</form>
																</li>
															</c:if>
															<c:if test="${house.type == 'SALE'}">
																<li>
																	<form method="post" action="/house/update-status/${house.id}" style="display: inline;">
																		<input type="hidden" name="status" value="SOLD">
																		<button type="submit" class="dropdown-item" onclick="return confirm('เปลี่ยนเป็น ขายแล้ว?')">
																			<i class="fas fa-check me-1"></i>ขายแล้ว
																		</button>
																	</form>
																</li>
															</c:if>
															<li><hr class="dropdown-divider"></li>
															<li>
																<form method="post" action="/house/update-status/${house.id}" style="display: inline;">
																	<input type="hidden" name="status" value="APPROVED">
																	<button type="submit" class="dropdown-item" onclick="return confirm('เปลี่ยนกลับเป็น อนุมัติแล้ว?')">
																		<i class="fas fa-undo me-1"></i>ยกเลิก
																	</button>
																</form>
															</li>
														</ul>
													</div>
												</c:if>

												<!-- ฟอร์มสำหรับลบ -->
												<form method="post" action="/house/delete/${house.id}"
													style="display: inline;"
													onsubmit="return confirmDelete(this, '${house.title}')">
													<button type="submit"
														class="btn btn-outline-danger btn-sm w-100">
														<i class="fas fa-trash me-1"></i>ลบ
													</button>
												</form>
											</div>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>

				<!-- สรุปจำนวน -->
				<div class="summary">
					<div class="d-flex justify-content-between align-items-center">
						<span class="text-muted"> <i class="fas fa-chart-bar me-2"></i>รวมทั้งหมด
							<strong>${houses.size()}</strong> ประกาศ
						</span>
						<div>
							<c:set var="approvedCount" value="0" />
							<c:set var="pendingCount" value="0" />
							<c:forEach var="house" items="${houses}">
								<c:if test="${house.status == 'APPROVED'}">
									<c:set var="approvedCount" value="${approvedCount + 1}" />
								</c:if>
								<c:if test="${house.status == 'PENDING'}">
									<c:set var="pendingCount" value="${pendingCount + 1}" />
								</c:if>
							</c:forEach>
							<small class="text-muted me-3"> <i
								class="fas fa-check-circle text-success me-1"></i>อนุมัติแล้ว:
								${approvedCount}
							</small> <small class="text-muted"> <i
								class="fas fa-clock text-warning me-1"></i>รออนุมัติ:
								${pendingCount}
							</small>
						</div>
					</div>
				</div>
			</c:otherwise>
		</c:choose>

		<!-- ปุ่มกลับ -->
<div class="mt-4">
    <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">
        <i class="fas fa-arrow-left me-2"></i>กลับหน้าหลัก
    </a>
</div>

	</div>
<!-- เรียกใช้ JS -->
     <script src="<c:url value='/js/myListings.js' />"></script>
	

</body>
</html>