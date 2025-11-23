package com.tka.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dto.DematAccountDto;
import com.tka.entity.DematAccount;
import com.tka.repository.DematAccountRepository;

@Service
public class DematAccountService {
	@Autowired
	DematAccountRepository accountRepository;
	
	@Autowired
	ModelMapper mapper;
	
	public String createUpdateAccount(DematAccount account) {
		String msg = "";
		try {
			if(account.getId()>0) {
				msg = "Account Updated";
			}else {
				msg= "Account Created";
			}
		LocalDateTime openingDate = LocalDateTime.now();
		account.setOpeningDate(openingDate.toString());
		accountRepository.save(account);
		
		
		} catch(Exception e) {
			e.printStackTrace();
			msg= "Something went wrong"; 
		}
		return msg;
		
		
	}

	public DematAccountDto getAccount(int id) {
		Optional<DematAccount> acc = accountRepository.findById(id);
		if(acc.isPresent()) {
			DematAccount entity = acc.get();
			DematAccountDto dto=mapper.map(entity, DematAccountDto.class);
			return dto;
		}
		
		return null;
		
		
	}
	public String deleteAccount(int id) {
		try {
			Optional<DematAccount> account = accountRepository.findById(id);
			if(account.isPresent()) {
				accountRepository.delete(account.get());;
				return "Account deleted";
			} else {
				return "account not exist to delete";
			}
	} catch(Exception e) {
		e.printStackTrace();
		return "Something went wrong";
	}
	}

	public List<DematAccount> getAllAccounts() {
		
		List<DematAccount> allAccounts = accountRepository.findAll();
		return allAccounts;
		
	}
	public Optional<DematAccount> getAccountByPan(String pan){
		Optional<DematAccount> byPanNumber = accountRepository.findByPanNumber(pan);
		return byPanNumber;
	}

	public List<DematAccount> getAccountByStatus_Broker(String status, String broker) {
		List<DematAccount> accounts = accountRepository.findByAccountStatusAndBrokerName(status, broker);
		return accounts;
	}
	public List<DematAccount> getAccountByGreaterThanId(int id) {
		List<DematAccount> accounts = accountRepository.findByIdGreaterThan(id);
		return accounts;
	}

	public int deleteInActiveAccounts() {
		List<DematAccount> byAccountStatus = accountRepository.findByAccountStatus("INACTIVE");
		accountRepository.deleteAll(byAccountStatus);
		return byAccountStatus.size();
		
	}
}
