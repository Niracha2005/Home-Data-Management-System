package com.springboot.service;

import com.springboot.model.ContactMessage;
import com.springboot.model.House;
import com.springboot.model.User;
import com.springboot.repository.ContactMessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContactMessageService {

    private static final Logger logger = LoggerFactory.getLogger(ContactMessageService.class);

    @Autowired
    private ContactMessageRepository messageRepository;

    // ส่งข้อความ
    public ContactMessage sendMessage(String name, String email, String phone, String message, House house, User recipient) {
        ContactMessage contactMessage = new ContactMessage();
        contactMessage.setSenderName(name);
        contactMessage.setSenderEmail(email);
        contactMessage.setSenderPhone(phone);
        contactMessage.setContent(message);
        contactMessage.setHouse(house);
        contactMessage.setRecipient(recipient);
        contactMessage.setIsRead(false);
        return messageRepository.save(contactMessage);
    }

    // ดึงข้อความตามผู้รับ (แบ่งหน้า)
    public Page<ContactMessage> getMessagesByRecipient(User recipient, Pageable pageable) {
        return messageRepository.findByRecipientIdOrderByCreatedAtDesc(recipient.getId(), pageable);
    }

    // นับจำนวนข้อความที่ยังไม่ได้อ่าน
    public long countUnreadMessagesByRecipient(User recipient) {
        return messageRepository.countByRecipientIdAndIsReadFalse(recipient.getId());
    }

    // อ่านข้อความ (ทีละข้อความ)
    @Transactional
    public boolean markAsRead(Integer messageId, Integer userId) {
        logger.debug("markAsRead called: messageId={}, userId={}", messageId, userId);

        if (messageId == null || userId == null) {
            logger.warn("markAsRead: null input");
            throw new RuntimeException("ข้อมูลไม่ครบถ้วน");
        }

        ContactMessage msg = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("ไม่พบข้อความ"));

        if (msg.getRecipient() == null || msg.getRecipient().getId() == null) {
            logger.info("markAsRead: message has no recipient id={}", messageId);
            throw new RuntimeException("ข้อความไม่มีผู้รับ");
        }

        Integer recipientId = msg.getRecipient().getId();
        logger.debug("markAsRead: recipientId={}", recipientId);

        if (!recipientId.equals(userId)) {
            logger.info("markAsRead: forbidden. recipientId={} userId={}", recipientId, userId);
            throw new RuntimeException("คุณไม่มีสิทธิ์อ่านข้อความนี้");
        }

        if (Boolean.TRUE.equals(msg.getIsRead())) {
            logger.debug("markAsRead: already read id={}", messageId);
            return true;
        }

        msg.setIsRead(true);
        messageRepository.save(msg);
        logger.info("markAsRead: marked read id={} by user={}", messageId, userId);
        return true;
    }

    // อ่านข้อความทั้งหมด
    @Transactional
    public void markMessageAsRead(User recipient) {
        List<ContactMessage> unread = messageRepository.findByRecipientIdAndIsReadFalse(recipient.getId());
        for (ContactMessage msg : unread) {
            msg.setIsRead(true);
        }
        messageRepository.saveAll(unread);
    }

    // ลบข้อความ
    @Transactional
    public void deleteMessage(Integer messageId, User recipient) {
        ContactMessage msg = messageRepository.findById(messageId).orElse(null);
        if (msg != null && msg.getRecipient() != null && 
            msg.getRecipient().getId() != null && recipient.getId() != null &&
            msg.getRecipient().getId().equals(recipient.getId())) {
            messageRepository.delete(msg);
        }
    }

    // ดึงรายละเอียดข้อความทั้งหมดของผู้ใช้ (ไม่แบ่งหน้า)
    @Transactional(readOnly = true)
    public List<ContactMessage> findByRecipientId(Integer recipientId) {
        List<ContactMessage> messages = messageRepository.findByRecipientId(recipientId);

        // ✅ Debug ตรวจสอบได้ว่าข้อมูลไม่ซ้ำ
        System.out.println("Fetched " + messages.size() + " messages for userId=" + recipientId);
        messages.forEach(m -> System.out.println("Message ID: " + m.getId()));

        return messages;
    }

}