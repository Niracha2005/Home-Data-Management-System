// ฟังก์ชั่นแสดง/ซ่อนรหัสผ่านสำหรับ Admin Login
	document.addEventListener('DOMContentLoaded', function() {
		const togglePassword = document.getElementById('togglePassword');
		const passwordInput = document.getElementById('password');
		const passwordIcon = togglePassword.querySelector('i');
		const loginForm = document.getElementById('adminLoginForm');
		const loginButton = document.getElementById('loginButton');
		
		// ฟังก์ชั่นแสดง/ซ่อนรหัสผ่าน
		togglePassword.addEventListener('click', function() {
			const type = passwordInput.getAttribute('type') === 'password' ? 'text' : 'password';
			passwordInput.setAttribute('type', type);
			
			if (type === 'text') {
				passwordIcon.classList.remove('fa-eye');
				passwordIcon.classList.add('fa-eye-slash');
				togglePassword.setAttribute('title', 'ซ่อนรหัสผ่าน');
				togglePassword.style.color = 'var(--primary-blue)';
			} else {
				passwordIcon.classList.remove('fa-eye-slash');
				passwordIcon.classList.add('fa-eye');
				togglePassword.setAttribute('title', 'แสดงรหัสผ่าน');
				togglePassword.style.color = '';
			}
		});
		
		// ฟังก์ชั่นเมื่อส่งฟอร์ม
		loginForm.addEventListener('submit', function(e) {
			const email = document.getElementById('email').value.trim();
			const password = document.getElementById('password').value.trim();
			
			if (!email || !password) {
				e.preventDefault();
				showError('กรุณากรอกข้อมูลให้ครบถ้วน');
				return;
			}
			
			// แสดง loading state
			loginButton.classList.add('loading');
			loginButton.innerHTML = '<i class="fas fa-spinner me-2"></i>กำลังเข้าสู่ระบบ...';
			loginButton.disabled = true;
		});
		
		// ฟังก์ชั่นแสดงข้อความ error
		function showError(message) {
			// สามารถเพิ่มการแสดงข้อความ error ได้ที่นี่
			console.log('Error:', message);
		}
		
		// Auto-focus ที่ช่องอีเมลเมื่อโหลดหน้า
		document.getElementById('email').focus();
	});