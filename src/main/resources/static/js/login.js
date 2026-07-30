// ฟังก์ชั่นแสดง/ซ่อนรหัสผ่าน
	document.addEventListener('DOMContentLoaded', function() {
		const togglePassword = document.getElementById('togglePassword');
		const passwordInput = document.getElementById('password');
		const passwordIcon = togglePassword.querySelector('i');
		const loginForm = document.querySelector('form[name="loginForm"]');
		const loginButton = document.getElementById('loginButton');
		
		// ฟังก์ชันสลับการแสดงรหัสผ่าน
		function togglePasswordVisibility() {
			const type = passwordInput.getAttribute('type') === 'password' ? 'text' : 'password';
			passwordInput.setAttribute('type', type);
			
			// สลับไอคอนและ tooltip ตามหลัก UX ที่ถูกต้อง:
			// - ตาเปิด (fa-eye) = แสดงรหัสผ่าน (เห็นตัวอักษร)
			// - ตาปิด (fa-eye-slash) = ซ่อนรหัสผ่าน (เห็นเป็นจุด)
			if (type === 'text') {
				// เมื่อแสดงรหัสผ่าน (เห็นตัวอักษร) -> เปลี่ยนเป็นตาเปิด
				passwordIcon.classList.remove('fa-eye-slash');
				passwordIcon.classList.add('fa-eye');
				togglePassword.setAttribute('title', 'ซ่อนรหัสผ่าน');
				togglePassword.setAttribute('aria-label', 'ซ่อนรหัสผ่าน');
			} else {
				// เมื่อซ่อนรหัสผ่าน (เห็นเป็นจุด) -> เปลี่ยนเป็นตาปิด
				passwordIcon.classList.remove('fa-eye');
				passwordIcon.classList.add('fa-eye-slash');
				togglePassword.setAttribute('title', 'แสดงรหัสผ่าน');
				togglePassword.setAttribute('aria-label', 'แสดงรหัสผ่าน');
			}
			
			// โฟกัสกลับไปที่ input
			passwordInput.focus();
		}
		
		// Event listener สำหรับปุ่มแสดง/ซ่อนรหัสผ่าน
		togglePassword.addEventListener('click', togglePasswordVisibility);
		
		// Event listener สำหรับปุ่ม Enter ในฟิลด์รหัสผ่าน
		passwordInput.addEventListener('keypress', function(e) {
			if (e.key === 'Enter') {
				loginForm.requestSubmit();
			}
		});
		
		// Form submission handler
		loginForm.addEventListener('submit', function(e) {
			const username = document.getElementById('usernameOrEmail').value.trim();
			const password = passwordInput.value.trim();
			
			if (!username || !password) {
				e.preventDefault();
				return;
			}
			
			// แสดงสถานะ loading
			loginButton.disabled = true;
			loginButton.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>กำลังเข้าสู่ระบบ...';
		});
		
		// Auto-focus on username field when page loads
		document.getElementById('usernameOrEmail').focus();
	});