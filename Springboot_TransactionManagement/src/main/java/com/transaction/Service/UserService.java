package com.transaction.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.transaction.Entity.UserEntity;
import com.transaction.Repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userrepo;
	
	public void debit(Long userid, Double amount) {
		UserEntity user1 = userrepo.findById(userid).orElseThrow();
		user1.setBalance(user1.getBalance() - amount);
		userrepo.save(user1);
	}
	public void credit(Long userid, Double amount) {
		
		UserEntity user1 = userrepo.findById(userid).orElseThrow();
		user1.setBalance(user1.getBalance() + amount);
		userrepo.save(user1);
		
	}
}
