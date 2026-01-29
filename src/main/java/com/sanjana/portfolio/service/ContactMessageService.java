package com.sanjana.portfolio.service;

import java.util.List;

import com.sanjana.portfolio.entity.ContactMessage;

public interface ContactMessageService {
	
	ContactMessage saveMessage(ContactMessage message);

    List<ContactMessage> getAllMessages();
}
