/**
 * 
 */
console.log('Script loaded'); // ดูว่า script โหลดหรือไม่
//อักเดตข้อมูล
document.getElementById('profileForm').addEventListener('submit', function(e) {
    e.preventDefault();

    const formData = new FormData(this);
    const tokenMeta = document.querySelector('meta[name="_csrf"]');
    const headerMeta = document.querySelector('meta[name="_csrf_header"]');
    const token = tokenMeta ? tokenMeta.getAttribute('content') : null;
    const header = headerMeta ? headerMeta.getAttribute('content') : null;

    fetch('/user/api/profile/update', {
        method: 'POST',
        headers: header && token ? { [header]: token } : {},
        body: formData
    })
    .then(res => res.json())
    .then(data => {
        if (data.success) {
            Swal.fire({
                icon: 'success',
                title: 'อัปเดตข้อมูลสำเร็จ',
                text: data.message,
                timer: 2000,
                showConfirmButton: false
            });
        } else {
            Swal.fire({
                icon: 'error',
                title: 'เกิดข้อผิดพลาด',
                text: data.message
            });
        }
    })
    .catch(err => {
        Swal.fire({
            icon: 'error',
            title: 'ไม่สามารถอัปเดตได้',
            text: err.message
        });
    });
});

//รหัสผ่าน
document.getElementById('changePasswordForm').addEventListener('submit', function(e) {
    e.preventDefault();

    const currentPassword = document.getElementById('currentPassword').value;
    const newPassword = document.getElementById('newPassword').value;
    const confirmPassword = document.getElementById('confirmPassword').value;

    if (newPassword !== confirmPassword) {
        Swal.fire({
            icon: 'error',
            title: 'รหัสผ่านไม่ตรงกัน',
            text: 'กรุณาตรวจสอบรหัสผ่านใหม่และยืนยันรหัสผ่านให้ตรงกัน'
        });
        return;
    }

    // ✅ ดึงค่า CSRF (ถ้ามี meta tag)
    const tokenMeta = document.querySelector('meta[name="_csrf"]');
    const headerMeta = document.querySelector('meta[name="_csrf_header"]');
    const token = tokenMeta ? tokenMeta.getAttribute('content') : null;
    const header = headerMeta ? headerMeta.getAttribute('content') : null;

    // ✅ ส่ง JSON
    const headers = {
        'Content-Type': 'application/json'
    };
    if (token && header) headers[header] = token;

    fetch('/user/change-password', {
        method: 'POST',
        headers: headers,
        body: JSON.stringify({
            currentPassword: currentPassword,
            newPassword: newPassword,
            confirmPassword: confirmPassword
        })
    })
    .then(response => response.json())
    .then(data => {
        if (data.success) {
            Swal.fire({
                icon: 'success',
                title: 'เปลี่ยนรหัสผ่านสำเร็จ',
                text: data.message,
                timer: 2000,
                showConfirmButton: false
            }).then(() => {
                document.getElementById('changePasswordForm').reset();
            });
        } else {
            Swal.fire({
                icon: 'error',
                title: 'ไม่สามารถเปลี่ยนรหัสผ่านได้',
                text: data.message
            });
        }
    })
    .catch(error => {
        console.error('Error:', error);
        Swal.fire({
            icon: 'error',
            title: 'เกิดข้อผิดพลาด',
            text: 'ไม่สามารถเปลี่ยนรหัสผ่านได้'
        });
    });
});

function togglePassword(inputId) {
    const input = document.getElementById(inputId);
    const icon = input.nextElementSibling;

    if (input.type === "password") {
        input.type = "text";
        icon.classList.remove("fa-eye");
        icon.classList.add("fa-eye-slash");
    } else {
        input.type = "password";
        icon.classList.remove("fa-eye-slash");
        icon.classList.add("fa-eye");
    }
}
function getCsrfHeaders() {
    console.log('getCsrfHeaders called'); // เพิ่ม log
    const metaToken = document.querySelector('meta[name="_csrf"]');
    const metaHeader = document.querySelector('meta[name="_csrf_header"]');
    const headers = { 'X-Requested-With': 'XMLHttpRequest' };
    if (metaToken && metaHeader) {
        const headerName = metaHeader.getAttribute('content')?.trim();
        const token = metaToken.getAttribute('content')?.trim();
        if(headerName && token) {
            headers[headerName] = token;
        }
    }
    console.log('CSRF headers:', headers); // เพิ่ม log
    return headers;
}

//================= Mark as Read =================
function markAsRead(messageId) {
    if (!messageId) return;

    fetch('/user/api/messages/' + messageId + '/read', {
        method: 'POST',
        headers: getCsrfHeaders()
    })
    .then(res => res.json())
    .then(data => {
        if(data.success) {
            // ใช้ SweetAlert2 แสดงผล
            Swal.fire({
                icon: 'success',
                title: 'ทำเป็นอ่านแล้ว',
                text: data.message || 'ข้อความนี้ถูกทำเครื่องหมายว่าอ่านเรียบร้อยแล้ว',
                timer: 2000,
                showConfirmButton: false
            });

            // เปลี่ยนสถานะของ DOM ไม่ต้องรีโหลด
            const msgCard = document.getElementById('msg-' + messageId);
            if(msgCard) {
                msgCard.classList.remove('unread');
                // ลบปุ่มทำเป็นอ่านแล้ว
                const btn = msgCard.querySelector('.btn-success');
                if(btn) btn.remove();

                // ลบ badge ยังไม่อ่าน
                const badge = msgCard.querySelector('.badge.bg-primary');
                if(badge) badge.remove();
            }
        } else {
            Swal.fire({
                icon: 'error',
                title: 'เกิดข้อผิดพลาด',
                text: data.message || 'ไม่สามารถทำเป็นอ่านแล้วได้'
            });
        }
    })
    .catch(err => {
        console.error(err);
        Swal.fire({
            icon: 'error',
            title: 'เกิดข้อผิดพลาด',
            text: 'ไม่สามารถเชื่อมต่อเซิร์ฟเวอร์ได้: ' + err.message
        });
    });
}

// ================= Delete Message =================
function deleteMessage(messageId) {
    if(!messageId) return;
    if(!confirm('คุณแน่ใจหรือไม่ที่จะลบข้อความนี้?')) return;

    fetch('/user/api/messages/' + messageId + '/delete', {
        method: 'DELETE',
        headers: getCsrfHeaders()
    })
    .then(res => res.json())
    .then(data => {
        if(data.success){
            Swal.fire({
                icon: 'success',
                title: 'ลบเรียบร้อย',
                text: data.message || 'ข้อความถูกลบแล้ว',
                timer: 2000,
                showConfirmButton: false
            });

            // ลบ DOM ของข้อความออกทันที
            const msgCard = document.getElementById('msg-' + messageId);
            if(msgCard) msgCard.remove();
        } else {
            Swal.fire({
                icon: 'error',
                title: 'เกิดข้อผิดพลาด',
                text: data.message || 'ไม่สามารถลบข้อความได้'
            });
        }
    })
    .catch(err => {
        console.error(err);
        Swal.fire({
            icon: 'error',
            title: 'เกิดข้อผิดพลาด',
            text: 'ไม่สามารถเชื่อมต่อเซิร์ฟเวอร์ได้: ' + err.message
        });
    });
}