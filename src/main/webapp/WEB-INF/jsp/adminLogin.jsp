<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="th">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>เข้าสู่ระบบผู้ดูแล - ระบบจัดการข้อมูลบ้าน</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">
	
<link rel="stylesheet" href="<c:url value='/css/adminlogin.css' />">


</head>
<body>

	<div class="login-container">
		<div class="login-header">
			<div class="container">
				<i class="fas fa-user-shield"></i>
				<h2>เข้าสู่ระบบผู้ดูแล</h2>
			</div>
		</div>

		<div class="login-body">
			<!-- ข้อความแจ้งเตือน -->
			<c:if test="${not empty error}">
				<div class="alert alert-danger alert-dismissible fade show" role="alert">
					<div class="d-flex align-items-center">
						<i class="fas fa-exclamation-triangle me-3 fs-5"></i>
						<div class="flex-grow-1">
							<strong class="d-block mb-1">เกิดข้อผิดพลาด</strong>
							<span class="d-block">${error}</span>
						</div>
						<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
					</div>
				</div>
			</c:if>

			<!-- ฟอร์มล็อกอิน Admin -->
			<form action="${pageContext.request.contextPath}/admin/login" method="post" class="login-form" id="adminLoginForm">
				<div class="form-fields">
					<div>
						<label for="email" class="form-label">
							<i class="fas fa-envelope"></i>อีเมลผู้ดูแล
						</label>
						<input type="email" class="form-control" id="email" name="email" 
							value="${email}"
							placeholder="กรอกอีเมลผู้ดูแลระบบ" required
							autocomplete="username">
					</div>

					<div>
						<label for="password" class="form-label">
							<i class="fas fa-lock"></i>รหัสผ่าน
						</label>
						<div class="password-input-group">
							<input type="password" class="form-control" id="password"
								name="password" placeholder="กรอกรหัสผ่านผู้ดูแลระบบ" required
								autocomplete="current-password">
							<button type="button" class="password-toggle" id="togglePassword" title="แสดงรหัสผ่าน">
								<i class="fas fa-eye"></i>
							</button>
						</div>
					</div>
				</div>

				<!-- ปุ่มเข้าสู่ระบบ -->
				<button type="submit" class="btn btn-admin-login" id="loginButton">
					<i class="fas fa-sign-in-alt me-2"></i>เข้าสู่ระบบผู้ดูแล
				</button>

				<div class="text-center mt-3">
					<p class="user-switch">
				
						<a href="${pageContext.request.contextPath}/user/login" class="text-decoration-none">
							เข้าสู่ระบบผู้ใช้ทั่วไป
						</a>
					</p>
					<a href="${pageContext.request.contextPath}/" class="back-home">
						<i class="fas fa-arrow-left me-2"></i>กลับหน้าหลัก
					</a>
				</div>
			</form>
		</div>
	</div>

	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
	 <!-- เรียกใช้ JS -->
    <script src="<c:url value='/js/adminlogin.js' />"></script>
</body>
</html>