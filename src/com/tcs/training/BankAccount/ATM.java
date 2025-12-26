package com.tcs.training.BankAccount;

public class ATM extends Thread{

	private Bank bank;
	private String name;

	
	public ATM(Bank bank,String name) {
		this.bank = bank;
		this.name=name;
		
	}
	
	public void run() {
		for(int i=1;i<=3;i++) {
		bank.deposit(201, 15000);
		System.out.println(this.name+" is running");
		}
	}
	
}
