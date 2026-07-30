// JavaScript สำหรับจัดการพรีวิวรูปภาพ
document.addEventListener('DOMContentLoaded', function() {
    const mainImageInput = document.getElementById('mainImage');
    const thumbnailImageInput = document.getElementById('thumbnailImage');
    const additionalImagesInput = document.getElementById('additionalImages');
    const imagePreview = document.getElementById('imagePreview');
    const maxAdditionalImages = 5;

    // ฟังก์ชันสร้างพรีวิว
    function createPreview(file, imageType) {
        const reader = new FileReader();
        
        reader.onload = function(e) {
            const previewItem = document.createElement('div');
            previewItem.className = 'preview-item';
            
            const img = document.createElement('img');
            img.src = e.target.result;
            img.alt = 'Preview';
            
            const removeBtn = document.createElement('button');
            removeBtn.className = 'remove-btn';
            removeBtn.innerHTML = '×';
            removeBtn.title = 'ลบรูปภาพ';
            
            // เพิ่ม badge ตามประเภทรูปภาพ
            const badge = document.createElement('div');
            badge.style.position = 'absolute';
            badge.style.top = '5px';
            badge.style.left = '5px';
            badge.style.padding = '2px 6px';
            badge.style.borderRadius = '4px';
            badge.style.fontSize = '10px';
            badge.style.fontWeight = 'bold';
            
            if (imageType === 'main') {
                badge.className = 'badge-main';
                badge.innerHTML = 'หลัก';
            } else if (imageType === 'thumbnail') {
                badge.className = 'badge-thumbnail';
                badge.innerHTML = 'รอง';
            } else {
                badge.className = 'badge-additional';
                badge.innerHTML = 'เพิ่ม';
            }
            
            removeBtn.onclick = function() {
                previewItem.remove();
                if (imageType === 'main') {
                    mainImageInput.value = '';
                } else if (imageType === 'thumbnail') {
                    thumbnailImageInput.value = '';
                } else {
                    updateAdditionalFilesInput();
                }
            };
            
            previewItem.appendChild(img);
            previewItem.appendChild(badge);
            previewItem.appendChild(removeBtn);
            imagePreview.appendChild(previewItem);
        };
        
        reader.readAsDataURL(file);
    }

    // ฟังก์ชันอัปเดต input files สำหรับรูปเพิ่มเติม
    function updateAdditionalFilesInput() {
        const currentFiles = Array.from(additionalImagesInput.files);
        const dt = new DataTransfer();
        
        // รักษาไฟล์เดิมที่ยังไม่ถูกลบ
        currentFiles.forEach(file => {
            const previewExists = Array.from(imagePreview.children).some(preview => {
                const img = preview.querySelector('img');
                return img && img.src.includes(file.name);
            });
            if (previewExists) {
                dt.items.add(file);
            }
        });
        
        additionalImagesInput.files = dt.files;
    }

    // Event listener สำหรับรูปภาพหลัก
    mainImageInput.addEventListener('change', function(e) {
        // ลบพรีวิวรูปหลักเก่า
        const oldMainPreviews = imagePreview.querySelectorAll('.preview-item');
        oldMainPreviews.forEach(preview => {
            const badge = preview.querySelector('.badge-main');
            if (badge) {
                preview.remove();
            }
        });
        
        if (e.target.files.length > 0) {
            createPreview(e.target.files[0], 'main');
        }
    });

    // Event listener สำหรับรูปภาพรอง
    thumbnailImageInput.addEventListener('change', function(e) {
        // ลบพรีวิวรูปรองเก่า
        const oldThumbnailPreviews = imagePreview.querySelectorAll('.preview-item');
        oldThumbnailPreviews.forEach(preview => {
            const badge = preview.querySelector('.badge-thumbnail');
            if (badge) {
                preview.remove();
            }
        });
        
        if (e.target.files.length > 0) {
            createPreview(e.target.files[0], 'thumbnail');
        }
    });

    // Event listener สำหรับรูปภาพเพิ่มเติม
    additionalImagesInput.addEventListener('change', function(e) {
        const files = Array.from(e.target.files);
        const currentCount = imagePreview.querySelectorAll('.badge-additional').length;
        
        if (files.length + currentCount > maxAdditionalImages) {
            alert('สามารถอัปโหลดรูปภาพเพิ่มเติมได้สูงสุด ${maxAdditionalImages} รูป');
            return;
        }
        
        files.forEach(file => {
            createPreview(file, 'additional');
        });
    });

    // ตรวจสอบก่อน submit
    document.getElementById('houseForm').addEventListener('submit', function(e) {
        if (!mainImageInput.files.length) {
            e.preventDefault();
            alert('กรุณาเลือกรูปภาพหลัก');
            return;
        }
        
        if (!thumbnailImageInput.files.length) {
            e.preventDefault();
            alert('กรุณาเลือกรูปภาพรอง (Thumbnail)');
            return;
        }
        
        const totalImages = mainImageInput.files.length + 
                          thumbnailImageInput.files.length + 
                          additionalImagesInput.files.length;
                          
        if (totalImages > 7) { // 1 รูปหลัก + 1 รูปรอง + 5 รูปเพิ่มเติม
            e.preventDefault();
            alert('สามารถอัปโหลดรูปภาพได้สูงสุด 7 รูป (1 รูปหลัก + 1 รูปรอง + 5 รูปเพิ่มเติม)');
            return;
        }
    });
})
document.addEventListener('DOMContentLoaded', function () {
  const form = document.getElementById('houseForm');
  const submitBtn = document.querySelector('.btn-submit');

  form.addEventListener('submit', function (e) {
    if (form.dataset.submitted === 'true') {
      e.preventDefault();                  // กันส่งซ้ำ
      return;
    }
    form.dataset.submitted = 'true';
    if (submitBtn) {
      submitBtn.disabled = true;
      submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>กำลังบันทึก...';
    }
  });
});
