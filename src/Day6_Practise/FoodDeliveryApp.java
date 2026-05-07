package Day6_Practise;

class OrderProcessing implements Runnable {
    public void run() {
        try {
            System.out.println("Order is being processed...");
            Thread.sleep(3000);
            System.out.println("Order processed successfully");
        } 
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

class PaymentProcessing implements Runnable {
    public void run() {
        try {
            System.out.println("Payment is processing...");
            Thread.sleep(2000);
            System.out.println("Payment successful!");
        } 
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

class Notification implements Runnable {
    public void run() {
        try {
            System.out.println("Sending notification...");
            Thread.sleep(1000);
            System.out.println("Notification sent!");
        } 
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class FoodDeliveryApp {
    public static void main(String[] args) {

        System.out.println("Order Placed!");

        // objects
        OrderProcessing op = new OrderProcessing();
        PaymentProcessing pp = new PaymentProcessing();
        Notification nt = new Notification();

        // Threads
        Thread t1 = new Thread(op);
        Thread t2 = new Thread(pp);
        Thread t3 = new Thread(nt);

        // Start Threads
        t1.start();
        t2.start();
        t3.start();
    }
}
