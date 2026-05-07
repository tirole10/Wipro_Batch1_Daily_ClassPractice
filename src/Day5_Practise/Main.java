package Day5_Practise;

import java.util.Scanner;

class BankAccount {
    
    private final int account_Number;  // final variable
    private String customer_Name;
    private double balance;

    // Constructor
    public BankAccount(int account_Number, String customer_Name, double balance) {
        this.account_Number = account_Number;
        this.customer_Name = customer_Name;
        this.balance = balance;
    }

    public void displayAccountDetails() {
    	System.out.println("=================");
        System.out.println("Account Number: " + account_Number);
        System.out.println("Customer Name: " + customer_Name);
        System.out.println("Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        sc.nextLine(); // buffer clear

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        // Object creation
        BankAccount acc = new BankAccount(accNo, name, balance);

        acc.displayAccountDetails();
        sc.close();

        
    }
}
