package Day7_Practise;

class FoodTask extends Thread {

    FoodTask(String name) {
        super(name); // set thread name
    }

    public void run() {
        try {
            System.out.println(getName() + " started");

            // show current thread
            System.out.println("Running Thread: " + Thread.currentThread().getName());

            // simulate work
            Thread.sleep(2000);

            System.out.println(getName() + " completed");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class FoodDeliveryApp {
    public static void main(String[] args) throws Exception {

        System.out.println("🍔 Order Placed!\n");

        // Create threads
        FoodTask order = new FoodTask("Order Processing");
        FoodTask payment = new FoodTask("Payment Processing");
        FoodTask notification = new FoodTask("Notification");

        // set priority
        order.setPriority(Thread.MAX_PRIORITY);
        payment.setPriority(Thread.NORM_PRIORITY);
        notification.setPriority(Thread.MIN_PRIORITY);

        // check alive before start
        System.out.println("Is Order thread alive? " + order.isAlive());

        // start threads
        order.start();
        payment.start();
        notification.start();

        // join method (wait for order to finish)
        order.join();

        System.out.println("\nOrder thread finished, continuing main thread...");

        // check alive after execution
        System.out.println("Is Order thread alive? " + order.isAlive());
    }
}
