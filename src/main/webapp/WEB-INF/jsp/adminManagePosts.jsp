<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html lang="th">
<head>
    <meta charset="UTF-8">
    <title>จัดการประกาศ - ระบบจัดการข้อมูลบ้าน</title>

 <!-- ลิงก์ไปยังไฟล์ CSS ที่แยกใหม่ -->
    <link rel="stylesheet" href="<c:url value='/css/adminManage.css' />">
</head>
    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <!-- SweetAlert2 -->
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

    <link rel="stylesheet" href="<c:url value='/css/adminManage.css' />">
</head>
<body>
<div class="container py-5">
    
    <!-- Page Header -->
    <div class="page-header">
        <h1 class="page-title">
            <i class="fas fa-tasks me-2"></i>จัดการประกาศ
        </h1>
        <a href="<c:url value='/admin/dashboard'/>" class="btn btn-caramel px-4">
            <i class="fas fa-arrow-left me-2"></i>กลับสู่แดชบอร์ด
        </a>
    </div>


    <!-- ส่วนเลือกสถานะ -->
    <div class="filter-bar d-flex align-items-center justify-content-start mb-4">
        <form method="get" action="<c:url value='/admin/managePosts'/>" class="m-0">
            <select name="status" class="form-select" style="width:300px" onchange="this.form.submit()">
                <option value="">-- เลือกสถานะทั้งหมด --</option>
                <option value="PENDING"  ${status == 'PENDING'  ? 'selected' : ''}>📝 รออนุมัติ</option>
                <option value="APPROVED" ${status == 'APPROVED' ? 'selected' : ''}>✅ อนุมัติแล้ว</option>
                <option value="RENTED"   ${status == 'RENTED'   ? 'selected' : ''}>🏠 เช่าแล้ว</option>
                <option value="SOLD"     ${status == 'SOLD'     ? 'selected' : ''}>💰 ขายแล้ว</option>
                <option value="REJECTED" ${status == 'REJECTED' ? 'selected' : ''}>❌ ปฏิเสธ</option>
            </select>
        </form>
    </div>

    <!-- ตารางประกาศ -->
    <div class="table-responsive">
        <c:if test="${not empty posts}">
            <table class="table table-hover align-middle text-center shadow-sm">
                <thead class="table-black">
                    <tr>
                        <th>#</th>
                        <th>ชื่อประกาศ</th>
                        <th>เจ้าของ</th>
                        <th>สถานะ</th>
                        <th>การจัดการ</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="house" items="${posts}">
                        <tr>
                            <td><strong>${house.id}</strong></td>
                            <td>${house.title}</td>
                            <td>${house.user.name}</td>
                            <td>
                                <span class="status-badge status-${house.status.name().toLowerCase()}">
                                    <c:choose>
                                        <c:when test="${house.status.name() == 'PENDING'}">📝 รออนุมัติ</c:when>
                                        <c:when test="${house.status.name() == 'APPROVED'}">✅ อนุมัติแล้ว</c:when>
                                        <c:when test="${house.status.name() == 'RENTED'}">🏠 เช่าแล้ว</c:when>
                                        <c:when test="${house.status.name() == 'SOLD'}">💰 ขายแล้ว</c:when>
                                        <c:when test="${house.status.name() == 'REJECTED'}">❌ ปฏิเสธ</c:when>
                                        <c:otherwise>❓ ไม่ทราบสถานะ</c:otherwise>
                                    </c:choose>
                                </span>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${house.status == 'APPROVED' or house.status == 'RENTED' or house.status == 'SOLD'}">
                                        <a href="<c:url value='/house/detail/${house.id}?redirect=/admin/managePosts'/>"
                                           class="btn btn-sm btn-info">
                                            <i class="fas fa-eye me-1"></i>ดู
                                        </a>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="<c:url value='/house/detail/${house.id}'/>"
                                           class="btn btn-sm btn-info">
                                            <i class="fas fa-eye me-1"></i>ดู
                                        </a>
                                       <a href="#" class="btn btn-sm btn-success"
   onclick="return showSuccess('อนุมัติแล้ว!', '<c:url value="/admin/posts/approve/${house.id}"/>')">
    <i class="fas fa-check me-1"></i>อนุมัติ
</a>

<a href="#" class="btn btn-sm btn-warning"
   onclick="return showSuccess('ปฏิเสธแล้ว!', '<c:url value="/admin/posts/reject/${house.id}"/>')">
    <i class="fas fa-xmark me-1"></i>ปฏิเสธ
</a>


                                        <a href="<c:url value='/admin/posts/delete/${house.id}'/>"
                                           class="btn btn-sm btn-danger"
                                           onclick="return confirm('คุณแน่ใจว่าต้องการลบประกาศนี้?')">
                                            <i class="fas fa-trash me-1"></i>ลบ
                                        </a>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <c:if test="${empty posts}">
            <div class="alert alert-warning text-center">
                ไม่มีประกาศตรงกับสถานะที่เลือก
            </div>
        </c:if>
    </div>
</div>

<!-- JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="<c:url value='/js/adminManager.js' />"></script>
</body>
</html>