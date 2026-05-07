package Daily_Practise;

public class BankAccount {

	private int balance;
	
	
	void setBalance(int b ) {
		balance = b;
	}
	
	int getBalance() {
		return balance;
	}
	
	void deposit(int amount1) {
		balance = balance + amount1;  
	    System.out.println("Amount Deposited: " + amount1);
	    System.out.println("Total Balance: " + balance);
	}
	
	void withdraw(int amount2) {
		if(balance>= amount2) {
			System.out.println("Withdraw Successfull...");
			balance = balance - amount2;
			System.out.println("Available balance: " + balance);
		}
		else
		{
			System.out.println("Insufficient Balance"); 
		}
	}
	
	public static void main(String[] args) {
		BankAccount B = new BankAccount();
		B.setBalance(20000);
		System.out.println(B.getBalance());
		
		B.deposit(5000);
		B.withdraw(4000);
		
	}
}
