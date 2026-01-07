package com.transaction.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.transaction.Service.UserWalletService;

@RestController
public class UserTransactionController {

	@Autowired
	private UserWalletService userwallet;
	
	@PostMapping("transfer")
	public String transfer
	(
			@RequestParam Long senderid,
			@RequestParam Long receiverid, 
			@RequestParam Double amount
			) {
		try {
			userwallet.transfer(senderid, receiverid, amount);
		}
		catch (Exception e) {
			return "Trancation failed...!" + e.getMessage();
		}
		return "Transaction Done successfully";
		
	}
	
}
