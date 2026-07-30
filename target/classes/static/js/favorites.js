function removeFavorite(houseId) {
    Swal.fire({
        title: 'ยืนยันการลบ',
        text: 'คุณต้องการลบบ้านนี้จากรายการโปรดหรือไม่?',
        icon: 'question',
        showCancelButton: true,
        confirmButtonColor: '#e74c3c',
        cancelButtonColor: '#3498db',
        confirmButtonText: 'ลบ',
        cancelButtonText: 'ยกเลิก',
        background: 'var(--white)',
        color: 'var(--text-dark)'
    }).then((result) => {
        if (result.isConfirmed) {
            $.ajax({
                url: contextPath + '/api/favorites/toggle',
                type: 'POST',
                data: { houseId: houseId },
                success: function(response) {
                    if (response.success) {
                        Swal.fire({
                            icon: 'success',
                            title: 'ลบจากรายการโปรดแล้ว',
                            showConfirmButton: false,
                            timer: 1500,
                            background: 'var(--white)',
                            color: 'var(--text-dark)'
                        }).then(() => {
                            location.reload();
                        });
                    } else {
                        Swal.fire({
                            icon: 'error',
                            title: 'เกิดข้อผิดพลาด',
                            text: response.message || 'ไม่สามารถลบได้',
                            background: 'var(--white)',
                            color: 'var(--text-dark)'
                        });
                    }
                },
                error: function(xhr, status, error) {
                    console.error('Delete favorite error:', xhr.responseText);
                    Swal.fire({
                        icon: 'error',
                        title: 'เกิดข้อผิดพลาด',
                        text: 'กรุณาลองใหม่อีกครั้ง',
                        background: 'var(--white)',
                        color: 'var(--text-dark)'
                    });
                }
            });
        }
    });
}
