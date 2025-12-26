package com.tcs.training.BankAccount;

public class Bank {


	private Account accounts[] = new Account[5];
	int index =-1;
	
	public Bank(){
		
	}
	
	public Bank(Account[] accounts){
		super();
		this.accounts = accounts;
	}

	public Account[] getAccounts() {
		return accounts;
	}
	
	/*public void setAccount(Account acc) {
			this.accounts = accounts;
		}*/

	public void addAccount(Account acc) {
		if(index <accounts.length-1) {
			this.accounts[++index] = acc;
		}
		else {
		System.out.println("operation cannot be performed");
	}
	}
	
	synchronized public double deposit(int accountNumber, double amount) {
		double newBal=0.0;
		//boolean flag=false;
		if(amount>0.0) {
		for(Account act:accounts) {
			if(act != null && act.getAccountNumber() == accountNumber) {
				act.setBalance(act.getBalance() + amount);
				newBal = act.getBalance();
				//System.out.println("new balance is:"+newBal);
				break;
			}
		}
		System.out.println("after deposit money : "+newBal);
	}else {
		System.out.println("amount should not be negative");
	}
		return newBal;
	}
	
}
