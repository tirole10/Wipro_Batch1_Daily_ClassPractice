package com.math.operations;

class PaymentImpl implements Payment {

    public void makePayment(double amount) {

        try {
            if (amount <= 0) {
                throw new Exception("Invalid amount!");
            }

            System.out.println("Payment of " + amount + " successful!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
