package Day4_assignment;

import java.util.Scanner;

class Payment {

    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    final void processPayment() {
        System.out.println("Processing secure payment of amount: " + amount);
        System.out.println("Payment successful!");
    }
}

class CreditCardPayment extends Payment {

    CreditCardPayment(double amount) {
        super(amount);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter payment amount: ");
        double amt = sc.nextDouble();

        CreditCardPayment payment = new CreditCardPayment(amt);

        payment.processPayment();
    }
}
