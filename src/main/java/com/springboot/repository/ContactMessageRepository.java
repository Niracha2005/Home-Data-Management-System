package com.springboot.repository;

import com.springboot.model.ContactMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Integer> {

    Page<ContactMessage> findByRecipientIdOrderByCreatedAtDesc(Integer recipientId, Pageable pageable);

    long countByRecipientIdAndIsReadFalse(Integer recipientId);

    List<ContactMessage> findByRecipientIdAndIsReadFalse(Integer recipientId);

    @Query("SELECT DISTINCT m FROM ContactMessage m WHERE m.recipient.id = :recipientId ORDER BY m.createdAt DESC")
    List<ContactMessage> findByRecipientId(@Param("recipientId") Integer recipientId);

}