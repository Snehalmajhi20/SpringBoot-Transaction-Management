package com.transaction.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class UserWalletService {

	@Autowired
	private UserService userservice;
	
	@Transactional
	public void transfer(Long senderid, Long receiverid, Double amount) {
		userservice.debit(senderid, amount);
		userservice.credit(receiverid, amount);
	}
	
}
