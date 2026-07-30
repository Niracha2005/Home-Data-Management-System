// ===== ฟังก์ชันแสดงข้อความแจ้งเตือน =====
function showAlert(type, message, containerId) {
    const container = document.getElementById(containerId);
    if (!container) return;

    // ล้างข้อความเดิมทั้งหมด
    container.innerHTML = '';

    // กำหนดสีและสัญลักษณ์ตามประเภท
    const styles = {
        danger: { bg: '#f8d7da', border: '#f5c2c7', color: '#842029', icon: '❌' },
        success: { bg: '#d1e7dd', border: '#badbcc', color: '#0f5132', icon: '✅' },
        warning: { bg: '#fff3cd', border: '#ffecb5', color: '#664d03', icon: '⚠️' },
        info: { bg: '#cfe2ff', border: '#b6d4fe', color: '#084298', icon: 'ℹ️' }
    };

    const style = styles[type] || styles.info;

    const alertDiv = document.createElement('div');
    alertDiv.style.cssText = `
        padding: 12px 20px;
        margin-bottom: 15px;
        border: 1px solid ${style.border};
        border-radius: 6px;
        background-color: ${style.bg};
        color: ${style.color};
        font-size: 14px;
        position: relative;
        animation: slideDown 0.3s ease-out;
    `;
    
    alertDiv.innerHTML = `
        <span style="font-size: 16px; margin-right: 8px;">${style.icon}</span>
        <span style="font-weight: 500;">${message}</span>
        <button onclick="this.parentElement.remove()" style="
            position: absolute;
            right: 10px;
            top: 50%;
            transform: translateY(-50%);
            background: none;
            border: none;
            font-size: 20px;
            cursor: pointer;
            color: ${style.color};
            opacity: 0.7;
            padding: 0;
            width: 24px;
            height: 24px;
            line-height: 1;
        " onmouseover="this.style.opacity='1'" onmouseout="this.style.opacity='0.7'">×</button>
    `;
    
    container.appendChild(alertDiv);
    
    // เลื่อนหน้าจอไปที่ข้อความแจ้งเตือน
    container.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
    
    // ซ่อนอัตโนมัติหลัง 5 วินาที
    setTimeout(() => {
        if (alertDiv.parentElement) {
            alertDiv.style.animation = 'slideUp 0.3s ease-out';
            setTimeout(() => alertDiv.remove(), 300);
        }
    }, 5000);
}

// เพิ่ม CSS Animation
if (!document.getElementById('alertAnimationStyle')) {
    const style = document.createElement('style');
    style.id = 'alertAnimationStyle';
    style.textContent = `
        @keyframes slideDown {
            from {
                opacity: 0;
                transform: translateY(-10px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        @keyframes slideUp {
            from {
                opacity: 1;
                transform: translateY(0);
            }
            to {
                opacity: 0;
                transform: translateY(-10px);
            }
        }
    `;
    document.head.appendChild(style);
}

// ===== ตรวจสอบฟอร์มสมัครสมาชิก =====
function validateForm(event) {
    const form = document.forms["registerForm"];
    const name = form["name"].value.trim();
    const email = form["email"].value.trim();
    const password = form["password"].value;
    const phone = form["phoneNumber"].value.trim();
    const alertContainer = 'registerAlert';

    // ตรวจสอบชื่อผู้ใช้
    const namePattern = /^[A-Za-zก-๙\s]{3,100}$/;
    if (name.length < 3) {
        showAlert('danger', 'ชื่อผู้ใช้ต้องมีความยาวอย่างน้อย 3 ตัวอักษร', alertContainer);
        event.preventDefault();
        return false;
    }
    if (name.length > 100) {
        showAlert('danger', 'ชื่อผู้ใช้ต้องมีความยาวไม่เกิน 100 ตัวอักษร', alertContainer);
        event.preventDefault();
        return false;
    }
    if (!namePattern.test(name)) {
        showAlert('danger', 'ชื่อผู้ใช้สามารถใช้ได้เฉพาะภาษาไทย ภาษาอังกฤษ และช่องว่างเท่านั้น', alertContainer);
        event.preventDefault();
        return false;
    }

    // ตรวจสอบอีเมล
    const allowedEmailChars = /^[A-Za-z0-9@._+-]+$/;
    const emailPattern = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
    
    if (!allowedEmailChars.test(email)) {
        showAlert('danger', 'อีเมลมีอักขระที่ไม่อนุญาต กรุณาใช้เฉพาะตัวอักษรภาษาอังกฤษ ตัวเลข และเครื่องหมาย @ . _ + -', alertContainer);
        event.preventDefault();
        return false;
    }
    if (!emailPattern.test(email)) {
        showAlert('danger', 'รูปแบบอีเมลไม่ถูกต้อง กรุณากรอกอีเมลในรูปแบบ example@mail.com', alertContainer);
        event.preventDefault();
        return false;
    }

    // ตรวจสอบรหัสผ่าน
    if (password.length < 8) {
        showAlert('danger', 'รหัสผ่านต้องมีความยาวอย่างน้อย 8 ตัวอักษร', alertContainer);
        event.preventDefault();
        return false;
    }
    if (password.length > 16) {
        showAlert('danger', 'รหัสผ่านต้องมีความยาวไม่เกิน 16 ตัวอักษร', alertContainer);
        event.preventDefault();
        return false;
    }
    
    const hasLetter = /[A-Za-z]/.test(password);
    const hasNumber = /\d/.test(password);
    const onlyAllowedChars = /^[A-Za-z\d]+$/.test(password);
    
    if (!hasLetter) {
        showAlert('danger', 'รหัสผ่านต้องมีตัวอักษรภาษาอังกฤษอย่างน้อย 1 ตัว', alertContainer);
        event.preventDefault();
        return false;
    }
    if (!hasNumber) {
        showAlert('danger', 'รหัสผ่านต้องมีตัวเลขอย่างน้อย 1 ตัว', alertContainer);
        event.preventDefault();
        return false;
    }
    if (!onlyAllowedChars) {
        showAlert('danger', 'รหัสผ่านสามารถใช้ได้เฉพาะตัวอักษรภาษาอังกฤษและตัวเลขเท่านั้น', alertContainer);
        event.preventDefault();
        return false;
    }

    // ตรวจสอบเบอร์โทรศัพท์
    const phonePattern = /^(06|08|09)[0-9]{8}$/;
    if (!phonePattern.test(phone)) {
        if (phone.length !== 10) {
            showAlert('danger', 'เบอร์โทรศัพท์ต้องมี 10 หลักเท่านั้น', alertContainer);
        } else if (!phone.startsWith('06') && !phone.startsWith('08') && !phone.startsWith('09')) {
            showAlert('danger', 'เบอร์โทรศัพท์ต้องขึ้นต้นด้วย 06, 08 หรือ 09 เท่านั้น', alertContainer);
        } else {
            showAlert('danger', 'เบอร์โทรศัพท์ไม่ถูกต้อง กรุณากรอกเฉพาะตัวเลข', alertContainer);
        }
        event.preventDefault();
        return false;
    }

    // ผ่านการตรวจสอบทั้งหมด
    return true;
}

// ===== ตรวจสอบฟอร์มเข้าสู่ระบบ =====
function validateLogin(event) {
    const form = document.forms["loginForm"];
    const usernameOrEmail = form["usernameOrEmail"].value.trim();
    const password = form["password"].value.trim();
    const alertContainer = 'loginAlert';

    if (usernameOrEmail === '' || password === '') {
        showAlert('danger', 'กรุณากรอกชื่อผู้ใช้/รหัสผ่าน', alertContainer);
        event.preventDefault(); // หยุด submit ถ้าว่าง
        return false;
    }

    return true;

}