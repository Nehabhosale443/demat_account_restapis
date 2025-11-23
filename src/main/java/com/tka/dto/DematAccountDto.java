package com.tka.dto;

public class DematAccountDto {
	private int id;
	private String accountNumber;
	private String holderName;
	
	
	private String accountStatus="ACTIVE";
	
	public DematAccountDto() {
		// TODO Auto-generated constructor stub
	}

	public DematAccountDto(int id, String accountNumber, String holderName, String brokerName, String accountStatus) {
		super();
		this.id = id;
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		
		this.accountStatus = accountStatus;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getHolderName() {
		return holderName;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	

	public String getAccountStatus() {
		return accountStatus;
	}

	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}

	@Override
	public String toString() {
		return "DematAccountDto [id=" + id + ", accountNumber=" + accountNumber + ", holderName=" + holderName
				+ ", accountStatus=" + accountStatus + "]";
	}
	

}
