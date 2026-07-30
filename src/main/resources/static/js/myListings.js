// JavaScript สำหรับยืนยันการลบและจัดการรูปภาพ 
function confirmDelete(form, title) {
    const confirmed = confirm(`คุณแน่ใจหรือไม่ว่าจะลบประกาศ "${title}" นี้?\n\nการลบนี้ไม่สามารถยกเลิกได้`);
    
    if (confirmed) {
        const submitBtn = form.querySelector('button[type="submit"]');
        submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-1"></i>กำลังลบ...';
        submitBtn.disabled = true;
        return true;
    }
    
    return false;
}

// ซ่อน alert หลังจาก 5 วินาที
document.addEventListener('DOMContentLoaded', function() {
    setTimeout(function() {
        const alerts = document.querySelectorAll('.alert');
        alerts.forEach(function(alert) {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        });
    }, 5000);
});