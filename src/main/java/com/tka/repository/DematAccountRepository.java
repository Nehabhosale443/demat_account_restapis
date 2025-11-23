package com.tka.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.entity.DematAccount;

@Repository
public interface DematAccountRepository extends JpaRepository<DematAccount, Integer>{
	public Optional<DematAccount> findByPanNumber(String pan);   //derived method
	public List<DematAccount> findByAccountStatusAndBrokerName(String status, String broker );
	public List<DematAccount> findByIdGreaterThan(int id);
	public List<DematAccount> findByAccountStatus(String status);
	


}
