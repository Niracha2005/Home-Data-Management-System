<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html lang="th">
<head>
    <meta charset="UTF-8">
    <title>โปรไฟล์ของฉัน - ระบบจัดการข้อมูลบ้าน</title>
    
    <!-- Bootstrap -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <!-- Font Awesome -->
    <link rel="stylesheet" 
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <!-- SweetAlert2 -->
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    
   <link rel="stylesheet" href="<c:url value='/css/profile.css' />">

 
</head>
<body>

<div class="container">
    <!-- Page Header -->
    <div class="page-header">
        <h1 class="page-title">
            <i class="fas fa-user-circle"></i>โปรไฟล์ของฉัน
        </h1>
        <a href="javascript:void(0);" class="btn btn-back" onclick="history.back();">
            <i class="fas fa-arrow-left me-2"></i>กลับ
        </a>
    </div>

    <!-- Profile Form -->
    <div class="profile-form">
        <h4 class="mb-3"><i class="fas fa-user-edit me-2"></i>ข้อมูลส่วนตัว</h4>
        <form id="profileForm">
            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label">ชื่อ:</label>
                    <input type="text" name="firstName" class="form-control" 
                           value="${user.firstName}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">นามสกุล:</label>
                    <input type="text" name="lastName" class="form-control" 
                           value="${user.lastName}" required>
                </div>
                <div class="col-12">
                    <label class="form-label">เบอร์โทร:</label>
                    <input type="text" name="phoneNumber" class="form-control" 
                           value="${user.phoneNumber}" required>
                </div>
                <div class="col-12">
                    <button type="submit" class="btn btn-primary">
                        <i class="fas fa-save me-2"></i>อัปเดตโปรไฟล์
                    </button>
                </div>
            </div>
        </form>
        <div id="profileMessage" class="success-message"></div>
    </div>

    <!-- Change Password Section -->
    <div class="password-section">
        <h3 class="section-header">
            <i class="fas fa-key"></i>เปลี่ยนรหัสผ่าน
        </h3>
        <div class="password-form">
            <form id="changePasswordForm">
                <div class="row g-3">
                    <div class="col-12">
                        <label class="form-label">รหัสผ่านเดิม:</label>
                        <div class="password-input-wrapper">
                            <input type="password" id="currentPassword" name="currentPassword" 
                                   class="form-control" required>
                            <i class="fas fa-eye password-toggle" onclick="togglePassword('currentPassword')"></i>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">รหัสผ่านใหม่:</label>
                        <div class="password-input-wrapper">
                            <input type="password" id="newPassword" name="newPassword" 
                                   class="form-control" required minlength="6">
                            <i class="fas fa-eye password-toggle" onclick="togglePassword('newPassword')"></i>
                        </div>
                        <small class="text-muted">ต้องมีอย่างน้อย 6 ตัวอักษร</small>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">ยืนยันรหัสผ่านใหม่:</label>
                        <div class="password-input-wrapper">
                            <input type="password" id="confirmPassword" name="confirmPassword" 
                                   class="form-control" required minlength="6">
                            <i class="fas fa-eye password-toggle" onclick="togglePassword('confirmPassword')"></i>
                        </div>
                    </div>
                    <div class="col-12">
                        <button type="submit" class="btn btn-warning">
                            <i class="fas fa-lock me-2"></i>เปลี่ยนรหัสผ่าน
                        </button>
                    </div>
                </div>
            </form>
            <div id="passwordMessage" class="success-message"></div>
        </div>
    </div>

    <!-- Messages Section -->
    <div class="messages-section">
        <h3 class="section-header">
            <i class="fas fa-envelope"></i>ข้อความที่ได้รับ
        </h3>
        <div class="messages-container">
            <c:if test="${not empty messages}">
                <c:forEach var="msg" items="${messages}">
                    <div id="msg-${msg.id}" class="message-card ${msg.isRead ? '' : 'unread'}">
                        <div class="message-sender">
                            <i class="fas fa-user me-2"></i>${msg.senderName}
                        </div>
                        <div class="message-contact">
                            <i class="fas fa-envelope me-1"></i>${msg.senderEmail}
                            <i class="fas fa-phone ms-3 me-1"></i>${msg.senderPhone}
                        </div>
                        <div class="message-content">
                            <i class="fas fa-quote-left me-2 text-muted"></i>
                            ${msg.content}
                        </div>
                        <div class="message-time">
                            <i class="fas fa-clock me-1"></i>
                            <c:choose>
                                <c:when test="${msg.createdAt != null}">${msg.createdAt}</c:when>
                                <c:otherwise>ไม่ระบุวันที่</c:otherwise>
                            </c:choose>
                            <c:if test="${!msg.isRead}">
                                <span class="badge bg-primary ms-2">
                                    <i class="fas fa-envelope me-1"></i>ยังไม่อ่าน
                                </span>
                            </c:if>
                        </div>
                        <div class="message-actions">
                            <c:if test="${!msg.isRead}">
                                <button type="button" class="btn btn-success btn-sm"
                                        onclick="markAsRead(${msg.id})">
                                    <i class="fas fa-check me-1"></i>ทำเป็นอ่านแล้ว
                                </button>
                            </c:if>
                            <button type="button" class="btn btn-danger btn-sm"
                                    onclick="deleteMessage(${msg.id})">
                                <i class="fas fa-trash me-1"></i>ลบ
                            </button>
                        </div>
                    </div>
                </c:forEach>
            </c:if>
            <c:if test="${empty messages}">
                <div class="alert alert-info">
                    <i class="fas fa-inbox fa-2x mb-3 d-block"></i>
                    <h4 class="mb-2">ยังไม่มีข้อความ</h4>
                    <p class="mb-0">คุณยังไม่ได้รับข้อความใดๆ</p>
                </div>
            </c:if>
        </div>
    </div>
</div>

<!-- CSRF Token for AJAX requests -->
<meta name="_csrf" content="${_csrf.token}" />
<meta name="_csrf_header" content="${_csrf.headerName}" />
<!-- เรียกใช้ JS -->
     <script src="<c:url value='/js/profile.js' />"></script>

</body>
</html>