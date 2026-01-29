package com.sanjana.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.portfolio.entity.ContactMessage;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

}
