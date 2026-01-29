package com.sanjana.portfolio.service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.portfolio.entity.ContactMessage;
import com.sanjana.portfolio.repository.ContactMessageRepository;
import com.sanjana.portfolio.service.ContactMessageService;

@Service
public class ContactMessageServiceImpl implements ContactMessageService {

	@Autowired
	private ContactMessageRepository contactMessageRepository;
	
	@Override
	public ContactMessage saveMessage(ContactMessage message) {
		return contactMessageRepository.save(message);
	}

	@Override
	public List<ContactMessage> getAllMessages() {
		return contactMessageRepository.findAll();
	}

}
