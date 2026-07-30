<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="th">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>เข้าสู่ระบบ - ระบบจัดการข้อมูลบ้าน</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="<c:url value='/css/login.css' />">

</head>
<body>

	<div class="login-container">
		<div class="login-header">
			<div class="container">
				<i class="fas fa-home"></i>
				<h2 class="mb-0">เข้าสู่ระบบ</h2>
			
			</div>
		</div>

		<div class="login-body">
			<!-- ข้อความแจ้งเตือน -->
			<c:if test="${not empty error}">
				<div class="alert alert-danger alert-dismissible fade show mb-4" role="alert">
					<i class="fas fa-exclamation-triangle me-2"></i> ${error}
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
			</c:if>

			<!-- ฟอร์มล็อกอิน -->
			<form name="loginForm" action="${pageContext.request.contextPath}/user/loginuser" method="post" novalidate>
				<div class="mb-4">
					<label for="usernameOrEmail" class="form-label">
						<i class="fas fa-user me-2" style="color: var(--primary-blue);"></i>ชื่อผู้ใช้หรืออีเมล
					</label>
					<input type="text" class="form-control" id="usernameOrEmail"
						name="usernameOrEmail" placeholder="กรอกชื่อผู้ใช้หรืออีเมล" 
						required autocomplete="username">
				</div>

				<div class="mb-4">
					<label for="password" class="form-label">
						<i class="fas fa-lock me-2" style="color: var(--primary-blue);"></i>รหัสผ่าน
					</label>
					<div class="password-input-group">
						<input type="password" class="form-control" id="password"
							name="password" placeholder="กรอกรหัสผ่าน" 
							required autocomplete="current-password"
							minlength="6">
						<!-- เริ่มต้นด้วยตาปิด (ซ่อนรหัสผ่าน) -->
						<button type="button" class="password-toggle" id="togglePassword" title="แสดงรหัสผ่าน">
							<i class="fas fa-eye-slash"></i>
						</button>
					</div>
				</div>

				<!-- Hidden field สำหรับ redirect URL -->
				<c:if test="${not empty redirectUrl}">
					<input type="hidden" name="redirectUrl" value="${redirectUrl}">
				</c:if>

				<button type="submit" class="btn btn-login" id="loginButton">
					<i class="fas fa-sign-in-alt me-2"></i>เข้าสู่ระบบ
				</button>

				<div class="links-section text-center">
					<p class="mb-3">
			
						<a href="${pageContext.request.contextPath}/user/register" class="text-decoration-none">
							<strong>สมัครสมาชิก</strong>
						</a>
					</p>
					<a href="${pageContext.request.contextPath}/" class="back-home">
						<i class="fas fa-home me-1"></i>กลับหน้าหลัก
					</a>
				</div>
			</form>
		</div>
	</div>

	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
	<script src="<c:url value='/js/login.js' />"></script>
	
</body>
</html>