package Day5_Practise;

import java.util.Scanner;

class Payment {

    double amount;

    // Constructor
    Payment(double amount) {
        this.amount = amount;
    }

    // final method (cannot be overridden)
    final void processPayment() {
        System.out.println("Processing secure payment of amount: " + amount);
        System.out.println("Payment successful!");
    }
}

// Subclass
class CreditCardPayment extends Payment {

    CreditCardPayment(double amount) {
        super(amount);
    }

}

public class finall {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter payment amount: ");
        double amt = sc.nextDouble();

        // Object creation
        CreditCardPayment payment = new CreditCardPayment(amt);

        // Calling final method
        payment.processPayment();
        sc.close();
    }
}