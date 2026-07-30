<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html lang="th">
<head>
    <meta charset="UTF-8">
    <title>สมัครสมาชิก - ระบบจัดการข้อมูลบ้าน</title>
    
    <!-- Bootstrap -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <!-- Font Awesome -->
    <link rel="stylesheet" 
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
          
    <link rel="stylesheet" href="<c:url value='/css/register.css' />">
     
    <!-- SweetAlert2 -->
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
</head>
<body>

<!-- ✅ ครอบทั้งหมดด้วย page-shell เพื่อจัดให้อยู่กึ่งกลาง -->
<div class="page-shell">
    <div class="register-container">
        <!-- Page Header -->
        <div class="page-header">
            <h1 class="page-title">
                <i class="fas fa-user-plus"></i> สมัครสมาชิก
            </h1>
            <p class="page-subtitle">สร้างบัญชีใหม่เพื่อเริ่มต้นใช้งานระบบ</p>
        </div>

        <!-- Error Message -->
        <c:if test="${not empty error}">
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle me-2"></i>${error}
            </div>
        </c:if>

        <!-- Register Alert -->
        <div id="registerAlert"></div>

        <!-- Register Form -->
        <form name="registerForm" 
              action="${pageContext.request.contextPath}/user/register"
              method="post" 
              onsubmit="return validateForm(event)" 
              novalidate 
              class="register-form">
            
            <div class="form-group">
                <label class="form-label">
                    <i class="fas fa-user me-2"></i>ชื่อผู้ใช้
                </label>
                <div class="input-with-icon">
                    <i class="fas fa-user"></i>
                    <input type="text" name="name" class="form-control" 
                           placeholder="กรอกชื่อผู้ใช้" required>
                </div>
            </div>

            <div class="form-group">
                <label class="form-label">
                    <i class="fas fa-envelope me-2"></i>อีเมล
                </label>
                <div class="input-with-icon">
                    <i class="fas fa-envelope"></i>
                    <input type="email" name="email" class="form-control" 
                           placeholder="กรอกอีเมล" required>
                </div>
            </div>

            <div class="form-group">
                <label class="form-label">
                    <i class="fas fa-lock me-2"></i>รหัสผ่าน
                </label>
                <div class="input-with-icon">
                    <i class="fas fa-lock"></i>
                    <input type="password" name="password" id="password" class="form-control" 
                           placeholder="กรอกรหัสผ่าน" required>
                </div>
                <div id="passwordStrength" class="password-strength"></div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label class="form-label">
                        <i class="fas fa-id-card me-2"></i>ชื่อจริง
                    </label>
                    <div class="input-with-icon">
                        <i class="fas fa-signature"></i>
                        <input type="text" name="firstName" class="form-control" 
                               placeholder="กรอกชื่อจริง" required>
                    </div>
                </div>

                <div class="form-group">
                    <label class="form-label">
                        <i class="fas fa-id-card me-2"></i>นามสกุล
                    </label>
                    <div class="input-with-icon">
                        <i class="fas fa-signature"></i>
                        <input type="text" name="lastName" class="form-control" 
                               placeholder="กรอกนามสกุล" required>
                    </div>
                </div>
            </div>

            <div class="form-group">
                <label class="form-label">
                    <i class="fas fa-phone me-2"></i>เบอร์โทรศัพท์
                </label>
                <div class="input-with-icon">
                    <i class="fas fa-phone"></i>
                    <input type="text" name="phoneNumber" class="form-control" 
                           placeholder="กรอกเบอร์โทรศัพท์" required>
                </div>
            </div>

            <button type="submit" class="btn btn-primary" id="submitBtn">
                <i class="fas fa-user-plus me-2"></i>สมัครสมาชิก
            </button>
        </form>

        <div class="login-link">
            <p>
                <a href="${pageContext.request.contextPath}/user/login">
                    <i class="fas fa-sign-in-alt me-1"></i>เข้าสู่ระบบ
                </a>
            </p>
        </div>
    </div>
</div>

<!-- JS -->
<script src="<c:url value='/js/auth.js' />"></script>
</body>
</html>
