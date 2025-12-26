package com.tcs.training.BankAccount;

public class TestBankAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bank bank = new Bank();
		
		 
		Account a1 = new Account(201,3000,"John");
		bank.addAccount(a1);
		
		Account a2=new Account(202,5000,"Geon");
		bank.addAccount(a2);
		
		Account a3=new Account(203,7000,"Jiyan");
		bank.addAccount(a3);
		
		Account a4=new Account(204,5000,"MGeon");
		bank.addAccount(a4);
		
		Account a5=new Account(205,9000,"MJiyan");
		bank.addAccount(a5);
		
		System.out.println("Main started...");
		ATM atm = new ATM(bank, "ATM");
		NetBanking nb = new NetBanking(bank, "NetBanking");
		UPI upi = new UPI(bank, "UPI");
		
		atm.start();
		//nb.start();
		upi.start();
		System.out.println("exited...");

	}

}
