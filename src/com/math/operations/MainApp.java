package com.math.operations;

public class MainApp {

    public static void main(String[] args) {

        Payment p = new PaymentImpl();

        p.makePayment(500);    // valid
        p.makePayment(-100);   // exception
    }
}
