package com.tka.controller;

import java.util.List;
import java.util.Optional;

import javax.crypto.spec.DESedeKeySpec;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.dto.DematAccountDto;
import com.tka.entity.DematAccount;
import com.tka.service.DematAccountService;

@RestController

public class DematAccountController {
	
	@Autowired
	DematAccountService accountService;
	
	
	@PostMapping(value = "/create-update-account")
	public String createOrUpdateAccount(@RequestBody DematAccount account) {
		String msg = accountService.createUpdateAccount(account);
		return msg;
		
	}
	@GetMapping("/get-account")
	public DematAccountDto getAccount(@RequestParam int id) {
		DematAccountDto account = accountService.getAccount(id);
		return account;
	}
	@DeleteMapping("/delete-account/{id}")
	public String deleteAccount(@PathVariable int id) {
		String msg = accountService.deleteAccount(id);
		return msg;
		
	}
	@GetMapping("/get-all-accounts")
	public List<DematAccount> getAllAccounts(){
		List<DematAccount> allAccounts = accountService.getAllAccounts();
		return allAccounts;	
	}
	@GetMapping("/get-account-by-pan")
	public Optional<DematAccount> getAccountByPan(@RequestParam String pan){
		Optional<DematAccount> accountByPan = accountService.getAccountByPan(pan);
		return accountByPan;
	}
	public List<DematAccount> getAccountByStatus_Broker(@RequestParam String status, String broker){
		List<DematAccount> list= accountService.getAccountByStatus_Broker(status,broker);
		return list;
		
	}
	@GetMapping("/get-account-by-greaterthan_id")
	public List<DematAccount> getAccountsByGreaterThanId(@RequestParam int id){
		List<DematAccount> list= accountService.getAccountByGreaterThanId(id);
		return list;
		
	}
	@DeleteMapping("/delete-inactive-account")
	public int deleteInActiveAccounts() {
		int count = accountService.deleteInActiveAccounts();
		return count;
		
		
	}

}
