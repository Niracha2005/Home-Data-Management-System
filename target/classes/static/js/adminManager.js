/**
 * แจ้งเตือนสำเร็จแล้วค่อย redirect (ใช้กับปุ่มลิงก์อนุมัติ/ปฏิเสธแบบ GET)
 * ตัวอย่างปุ่ม: onclick="return showSuccess('ปฏิเสธแล้ว!', '<c:url value="/admin/posts/reject/${house.id}"/>')"
 */
function showSuccess(message, url) {
  Swal.fire({
    icon: 'success',
    title: message,
    showConfirmButton: false,
    timer: 2000, 
    background: '#ffffff',
    color: '#333333'
  }).then(() => {
    // ดีเลย์การ redirect เล็กน้อยเพื่อให้การแจ้งเตือนแสดงผลก่อน
    setTimeout(() => {
      window.location.href = url; // เปลี่ยนเส้นทางไปยัง URL
    }, 1500);
  });
  return false; // ป้องกันการคลิกที่ <a href="#"> ทันที
}



/**
 * ยืนยันก่อน submit ฟอร์ม (ใช้กับ <form method="post" ... onsubmit="return confirmReject(event)">)
 */
function confirmReject(e) {
  e.preventDefault();
  const form = e.target;

  Swal.fire({
    icon: 'warning',
    title: 'ยืนยันการปฏิเสธ?',
    text: 'รายการนี้จะถูกเปลี่ยนสถานะเป็นปฏิเสธ',
    showCancelButton: true,
    confirmButtonText: 'ใช่, ปฏิเสธ',
    cancelButtonText: 'ยกเลิก'
  }).then((res) => {
    if (res.isConfirmed) {
      form.submit();
    }
  });

  return false; // กันไม่ให้ form ส่งไปก่อน
}