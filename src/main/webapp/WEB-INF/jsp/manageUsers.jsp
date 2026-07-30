<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="th">
<head>
    <meta charset="UTF-8">
    <title>จัดการผู้ใช้งาน - ระบบจัดการข้อมูลบ้าน</title>

    <!-- Bootstrap -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <!-- Font Awesome -->
    <link rel="stylesheet" 
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <!-- SweetAlert2 -->
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    
   <link rel="stylesheet" href="<c:url value='/css/manageUsers.css' />">

 
</head>
<body>

<div class="container">
    <!-- Page Header -->
    <div class="page-header">
        <h1 class="page-title">
            <i class="fas fa-users-cog"></i>จัดการผู้ใช้งาน
        </h1>
        <a href="<c:url value='/admin/dashboard'/>" class="btn btn-back">
            <i class="fas fa-arrow-left me-2"></i>กลับสู่แดชบอร์ด
        </a>
    </div>

    <!-- ช่องค้นหา -->
    <div class="search-form">
        <form class="row g-3" method="get" action="<c:url value='/admin/manageUsers'/>">
            <div class="col-md-8">
                <input type="text" name="keyword" class="form-control"
                       placeholder="🔍 ค้นหาชื่อผู้ใช้หรืออีเมล"
                       value="${param.keyword}">
            </div>
            <div class="col-md-4">
                <button type="submit" class="btn btn-primary w-100">
                    <i class="fas fa-search me-2"></i>ค้นหา
                </button>
            </div>
        </form>
    </div>

    <!-- Users Table -->
    <div class="table-container">
        <div class="table-responsive">
            <table class="table table-bordered table-striped table-hover align-middle">
                <thead class="table-dark text-center">
                <tr>
                    <th>#</th>
                    <th><i class="fas fa-user me-2"></i>ชื่อผู้ใช้</th>
                    <th><i class="fas fa-envelope me-2"></i>อีเมล</th>
                    <th><i class="fas fa-shield-alt me-2"></i>สิทธิ์</th>
                    <th><i class="fas fa-circle me-2"></i>สถานะ</th>
                    <th><i class="fas fa-cogs me-2"></i>การจัดการ</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="user" items="${users}">
                    <tr>
                        <td class="text-center fw-bold">${user.id}</td>
                        <td>
                            <div class="d-flex align-items-center">
                                <i class="fas fa-user-circle me-2 text-primary"></i>
                                ${user.name}
                            </div>
                        </td>
                        <td>
                            <div class="d-flex align-items-center">
                                <i class="fas fa-envelope me-2 text-muted"></i>
                                ${user.email}
                            </div>
                        </td>
                        <td class="text-center">
                            <span class="badge ${user.role == 'ADMIN' ? 'bg-primary' : 'bg-secondary'}">
                                <i class="fas ${user.role == 'ADMIN' ? 'fa-crown' : 'fa-user'} me-1"></i>
                                ${user.role}
                            </span>
                        </td>
                        <td class="text-center">
                            <span class="badge ${user.isActive ? 'bg-success' : 'bg-danger'}">
                                <i class="fas ${user.isActive ? 'fa-check-circle' : 'fa-times-circle'} me-1"></i>
                                ${user.isActive ? 'ใช้งานได้' : 'ระงับแล้ว'}
                            </span>
                        </td>
                        <td class="text-center">
                            <a href="<c:url value='/admin/users/toggleStatus/${user.id}'/>"
                               class="btn btn-sm ${user.isActive ? 'btn-warning' : 'btn-success'}"
                               onclick="return confirmAction('${user.isActive ? 'ระงับ' : 'ปลดล็อก'}บัญชีผู้ใช้นี้หรือไม่?', 'เปลี่ยนสถานะสำเร็จ!')">
                                <i class="fas ${user.isActive ? 'fa-lock' : 'fa-unlock'} me-1"></i>
                                ${user.isActive ? 'ระงับ' : 'ปลดล็อก'}
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <c:if test="${empty users}">
        <div class="alert alert-info text-center mt-4">
            <i class="fas fa-search fa-2x mb-3 d-block"></i>
            <h4 class="mb-2">ไม่พบผู้ใช้ที่ตรงกับคำค้นหา</h4>
            <p class="mb-0">ลองปรับเปลี่ยนคำค้นหาหรือลบคีย์เวิร์ดเพื่อดูผู้ใช้ทั้งหมด</p>
        </div>
    </c:if>
</div>
<!-- เรียกใช้ JS -->
  <script src="<c:url value='/js/manageUsers.js' />"></script>


</body>
</html>