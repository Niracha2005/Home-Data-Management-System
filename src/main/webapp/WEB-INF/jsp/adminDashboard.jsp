<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="th">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Admin Dashboard</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="<c:url value='/css/dashboard.css' />">
</head>
<body>
 <div class="d-flex">

    <!-- Sidebar -->
    <nav class="sidebar p-3 shadow">
        <h4 class="text-center mb-4 border-bottom pb-2">Admin Panel</h4>
        <ul class="nav flex-column">
            <li class="nav-item">
                <a class="nav-link active" href="${contextPath}/admin/dashboard">
                    <i class="fas fa-fw fa-tachometer-alt me-2"></i> Dashboard
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link" href="${contextPath}/admin/managePosts">
                    <i class="fas fa-fw fa-house-user me-2"></i> จัดการประกาศ
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link" href="${contextPath}/admin/manageUsers">
                    <i class="fas fa-fw fa-users me-2"></i> จัดการผู้ใช้
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link" href="${contextPath}/user/logout">
                    <i class="fas fa-fw fa-sign-out-alt me-2"></i> ออกจากระบบ
                </a>
            </li>
        </ul>
    </nav>

    <!-- Content -->
    <div id="content" class="p-4 flex-grow-1">
        <h1 class="h3 mb-4 text-gray-800">แดชบอร์ดผู้ดูแลระบบ</h1>

        <!-- Dashboard Summary Cards -->
        <div class="row mb-4">
            <div class="col-xl-3 col-md-6 mb-4">
                <div class="summary-card users">
                    <h4>ผู้ใช้ทั้งหมด</h4>
                    <div class="value">
                        <fmt:formatNumber value="${totalUsers}" pattern="#,##0" />
                    </div>
                    <i class="fas fa-users card-icon"></i>
                </div>
            </div>

            <div class="col-xl-3 col-md-6 mb-4">
                <div class="summary-card listings">
                    <h4>ประกาศทั้งหมด</h4>
                    <div class="value">
                        <fmt:formatNumber value="${totalHouses}" pattern="#,##0" />
                    </div>
                    <i class="fas fa-home card-icon"></i>
                </div>
            </div>

            <div class="col-xl-3 col-md-6 mb-4">
                <div class="summary-card pending">
                    <h4>รออนุมัติ</h4>
                    <div class="value">
                        <fmt:formatNumber value="${pendingPosts}" pattern="#,##0" />
                    </div>
                    <i class="fas fa-hourglass-half card-icon"></i>
                </div>
            </div>

            <div class="col-xl-3 col-md-6 mb-4">
                <div class="summary-card approved">
                    <h4>อนุมัติแล้ว</h4>
                    <div class="value">
                        <fmt:formatNumber value="${approvedPosts}" pattern="#,##0" />
                    </div>
                    <i class="fas fa-check-circle card-icon"></i>
                </div>
            </div>
        </div>

        <hr class="mb-4">

        <!-- House List Table -->
        <div class="card shadow mb-4">
            <div class="table-header">
                <i class="fas fa-list"></i>
                รายการบ้านทั้งหมดที่มีในระบบ
                (แสดง <fmt:formatNumber value="${totalHouses}" pattern="#,##0" /> รายการ)
            </div>

            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-bordered table-hover" id="dataTable" width="100%" cellspacing="0">
                        <thead class="table-light">
                            <tr>
                                <th>รูปภาพ</th>
                                <th>ID</th>
                                <th>ชื่อประกาศ</th>
                                <th>ประเภท</th>
                                <th>ราคา</th>
                                <th>ผู้ประกาศ</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${houses}" var="house">
                                <tr>
                                    <td>
                                        <img src="${houseImages[house.id]}"
                                             class="house-thumb"
                                             alt="${house.title}"
                                             onerror="this.onerror=null; this.src='${contextPath}/images/default-house.jpg';">
                                    </td>
                                    <td>${house.id}</td>
                                    <td>
                                        <a href="${contextPath}/house/detail/${house.id}" class="text-decoration-none">
                                            ${house.title}
                                        </a>
                                    </td>
                                    <td>${house.type}</td>
                                    <td class="text-end">
                                        <fmt:formatNumber value="${house.price}" pattern="#,##0.00" /> ฿
                                    </td>
                                    <td>${house.user.firstName} ${house.user.lastName}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>

                    <c:if test="${empty houses}">
                        <div class="alert alert-light text-center" role="alert">
                            ยังไม่มีรายการบ้านในระบบ
                        </div>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</div>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>