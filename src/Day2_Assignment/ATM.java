package Day2_Assignment;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 1000;

        System.out.println("1.Check Balance 2.Deposit 3.Withdraw 4.Exit");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Balance: " + balance);
                break;
            case 2:
                System.out.print("Enter amount: ");
                int dep = sc.nextInt();
                balance += dep;
                System.out.println("Updated Balance: " + balance);
                break;
            case 3:
                System.out.print("Enter amount: ");
                int wd = sc.nextInt();
                if (wd <= balance) {
                    balance -= wd;
                    System.out.println("Updated Balance: " + balance);
                } else {
                    System.out.println("Insufficient Balance");
                }
                break;
            case 4:
                System.out.println("Exit");
                break;
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
