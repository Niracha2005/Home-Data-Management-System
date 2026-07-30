function confirmAction(message, successMsg) {
    event.preventDefault();
    const url = event.currentTarget.getAttribute('href');

	Swal.fire({
	    title: 'ยืนยันการทำรายการ',
	    text: message,
	    icon: 'question',
	    showCancelButton: true,
	    confirmButtonColor: '#3498db',
	    cancelButtonColor: '#e74c3c',
	    confirmButtonText: 'ตกลง',
	    cancelButtonText: 'ยกเลิก',
	    background: '#ffffff', // ใช้สีที่แน่นอนแทนตัวแปร
	    color: '#333333',   // ใช้สีที่แน่นอนแทนตัวแปร
	}).then((result) => {
	    if (result.isConfirmed) {
	        fetch(url)
	            .then(() => {
	                Swal.fire({
	                    icon: 'success',
	                    title: successMsg,
	                    showConfirmButton: false,
	                    timer: 1500,
	                    background: '#f1ede6',  // ใช้สีที่แน่นอนแทนตัวแปร
	                    color: '#333333'    // ใช้สีที่แน่นอนแทนตัวแปร
	                }).then(() => {
	                    location.reload();
	                });
	            });
	    }
	});

    return false;
}
