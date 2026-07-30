$(document).ready(function () {
    // ✅ ไม่ต้องใช้ CSRF Token เพราะปิดไว้แล้ว
    console.log('✅ houseDetail.js loaded');

    // ✅ ตั้งค่า AJAX error handler แบบ global
    $(document).ajaxError(function(event, jqXHR, ajaxSettings, thrownError) {
        console.error('❌ AJAX Error:', {
            url: ajaxSettings.url,
            status: jqXHR.status,
            statusText: jqXHR.statusText,
            responseText: jqXHR.responseText,
            error: thrownError
        });
    });

    // ✅ Toggle Favorite
    $('#favoriteBtn').click(function () {
        const $btn = $(this);
        
        // ป้องกันการคลิกซ้ำ
        if ($btn.prop('disabled')) {
            return;
        }
        
        $btn.prop('disabled', true);

        const requestUrl = contextPath + '/api/favorites/toggle';
        console.log('🔵 Sending request to:', requestUrl);
        console.log('🔵 Request data:', { houseId: houseId });
        console.log('🔵 CSRF Token:', token);
        console.log('🔵 CSRF Header:', header);

        $.ajax({
            url: requestUrl,
            type: 'POST',
            data: { houseId: houseId },
            timeout: 10000, // timeout 10 วินาที
			beforeSend: function (xhr) {
			  // ใส่ CSRF ถ้าเปิด Spring Security CSRF ไว้
			  if (typeof header !== 'undefined' && typeof token !== 'undefined' && header && token) {
			    xhr.setRequestHeader(header, token);   // <— บรรทัดสำคัญ
			  }
			},
            success: function (data) {
                console.log('✅ Toggle Favorite Success:', data);
                
                if (data.success) {
                    $('#favoriteCount').text(data.favoriteCount);
                    $('#favoriteBtn').toggleClass('active', data.isFavorite);

                    Swal.fire({
                        icon: 'success',
                        title: data.isFavorite ? 'เพิ่มในรายการโปรดแล้ว' : 'ลบออกจากรายการโปรดแล้ว',
                        timer: 1500,
                        showConfirmButton: false
                    });
                } else {
                    Swal.fire({
                        icon: 'error',
                        title: 'เกิดข้อผิดพลาด',
                        text: data.message || 'ไม่สามารถดำเนินการได้'
                    });
                }
            },
            error: function (xhr, status, error) {
                console.error('❌ Toggle Favorite Error:', {
                    status: xhr.status,
                    statusText: xhr.statusText,
                    responseText: xhr.responseText,
                    error: error
                });

                let errorMessage = 'ไม่สามารถเชื่อมต่อกับเซิร์ฟเวอร์ได้';
                let shouldRedirect = false;
                
                // ✅ จัดการ response เป็น JSON
                try {
                    const response = JSON.parse(xhr.responseText);
                    if (response.redirectUrl) {
                        shouldRedirect = true;
                        errorMessage = response.message || 'กรุณาเข้าสู่ระบบก่อน';
                    }
                } catch (e) {
                    // ไม่ใช่ JSON response
                }
                
                if (xhr.status === 403) {
                    errorMessage = 'ไม่มีสิทธิ์ในการดำเนินการ กรุณาเข้าสู่ระบบใหม่';
                    shouldRedirect = true;
                } else if (xhr.status === 401) {
                    errorMessage = 'กรุณาเข้าสู่ระบบก่อนใช้งาน';
                    shouldRedirect = true;
                } else if (xhr.status === 404) {
                    errorMessage = 'ไม่พบข้อมูลบ้าน';
                } else if (xhr.status === 500) {
                    errorMessage = 'เกิดข้อผิดพลาดที่เซิร์ฟเวอร์';
                } else if (status === 'timeout') {
                    errorMessage = 'หมดเวลาการเชื่อมต่อ กรุณาลองใหม่อีกครั้ง';
                }

                Swal.fire({
                    icon: 'error',
                    title: 'เกิดข้อผิดพลาด',
                    text: errorMessage,
                    footer: xhr.status ? 'รหัสข้อผิดพลาด: ' + xhr.status : ''
                }).then(function() {
                    if (shouldRedirect) {
                        // ✅ Redirect ไปหน้า login พร้อม redirect URL
                        const currentUrl = window.location.href;
                        window.location.href = contextPath + '/user/login?redirectUrl=' + encodeURIComponent(currentUrl);
                    }
                });
            },
            complete: function() {
                $btn.prop('disabled', false);
            }
        });
    });

    // ✅ Send Contact Message
    $('#sendMessageBtn').click(function () {
        const $btn = $(this);
        
        // Validate form
        const contactName = $('#contactName').val().trim();
        const contactPhone = $('#contactPhone').val().trim();
        const contactEmail = $('#contactEmail').val().trim();
        const message = $('#contactMessage').val().trim();

        if (!contactName) {
            Swal.fire({
                icon: 'warning',
                title: 'กรุณากรอกชื่อ',
                text: 'โปรดระบุชื่อของคุณ'
            });
            return;
        }

        if (!contactPhone) {
            Swal.fire({
                icon: 'warning',
                title: 'กรุณากรอกเบอร์โทร',
                text: 'โปรดระบุเบอร์โทรศัพท์'
            });
            return;
        }

        if (!contactEmail) {
            Swal.fire({
                icon: 'warning',
                title: 'กรุณากรอกอีเมล',
                text: 'โปรดระบุอีเมลของคุณ'
            });
            return;
        }

        if (!message) {
            Swal.fire({
                icon: 'warning',
                title: 'กรุณากรอกข้อความ',
                text: 'โปรดระบุข้อความที่ต้องการส่ง'
            });
            return;
        }

        // ป้องกันการคลิกซ้ำ
        if ($btn.prop('disabled')) {
            return;
        }
        
        $btn.prop('disabled', true).html('<i class="fas fa-spinner fa-spin me-2"></i>กำลังส่ง...');

        const contactData = {
            houseId: houseId,
            contactName: contactName,
            contactPhone: contactPhone,
            contactEmail: contactEmail,
            message: message
        };

        console.log('📤 Sending contact message:', contactData);

        $.ajax({
            url: contextPath + '/user/api/contact',
            type: 'POST',
            data: contactData,
            timeout: 15000, // timeout 15 วินาที
            success: function (data) {
                console.log('✅ Contact Message Success:', data);
                
                Swal.fire({
                    icon: data.success ? 'success' : 'error',
                    title: data.message || (data.success ? 'ส่งข้อความเรียบร้อยแล้ว' : 'ส่งข้อความไม่สำเร็จ')
                });

                if (data.success) {
                    $('#contactMessage').val('');
                }
            },
            error: function (xhr, status, error) {
                console.error('❌ Contact Message Error:', {
                    status: xhr.status,
                    statusText: xhr.statusText,
                    responseText: xhr.responseText,
                    error: error
                });

                let errorMessage = 'กรุณาลองใหม่อีกครั้ง';
                
                if (xhr.status === 403) {
                    errorMessage = 'ไม่มีสิทธิ์ในการส่งข้อความ กรุณาเข้าสู่ระบบใหม่';
                } else if (xhr.status === 401) {
                    errorMessage = 'กรุณาเข้าสู่ระบบก่อนส่งข้อความ';
                    setTimeout(function() {
                        window.location.href = contextPath + '/user/login';
                    }, 2000);
                } else if (xhr.status === 400) {
                    errorMessage = 'ข้อมูลไม่ถูกต้อง กรุณาตรวจสอบอีกครั้ง';
                } else if (xhr.status === 500) {
                    errorMessage = 'เกิดข้อผิดพลาดที่เซิร์ฟเวอร์';
                } else if (status === 'timeout') {
                    errorMessage = 'หมดเวลาการเชื่อมต่อ กรุณาลองใหม่อีกครั้ง';
                } else if (status === 'error' && xhr.status === 0) {
                    errorMessage = 'ไม่สามารถเชื่อมต่อกับเซิร์ฟเวอร์ได้ กรุณาตรวจสอบการเชื่อมต่ออินเทอร์เน็ต';
                }

                Swal.fire({
                    icon: 'error',
                    title: 'เกิดข้อผิดพลาด',
                    text: errorMessage,
                    footer: xhr.status ? 'รหัสข้อผิดพลาด: ' + xhr.status : ''
                });
            },
            complete: function() {
                $btn.prop('disabled', false).html('<i class="fas fa-paper-plane me-2"></i>ส่งข้อความ');
            }
        });
    });

    // ✅ Initialize Slick Carousel (ถ้ามี)
    if ($('.gallery-main').length > 0 && $('.gallery-main').children().length > 0) {
        $('.gallery-main').slick({
            slidesToShow: 1,
            slidesToScroll: 1,
            arrows: true,
            fade: true,
            asNavFor: '.gallery-thumbs'
        });

        $('.gallery-thumbs').slick({
            slidesToShow: 4,
            slidesToScroll: 1,
            asNavFor: '.gallery-main',
            dots: false,
            centerMode: true,
            focusOnSelect: true,
            responsive: [
                {
                    breakpoint: 768,
                    settings: {
                        slidesToShow: 3
                    }
                },
                {
                    breakpoint: 480,
                    settings: {
                        slidesToShow: 2
                    }
                }
            ]
        });
    }
});