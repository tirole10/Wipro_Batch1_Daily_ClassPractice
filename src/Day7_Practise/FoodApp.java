package Day7_Practise;

class Order {
    int total = 0;

    synchronized void addAmount(int amount) {
        total = total + amount;
    }
}

public class FoodApp {
    public static void main(String[] args) throws Exception {

        Order obj = new Order();

        Thread t1 = new Thread(() -> {
            for(int i = 0; i < 1000; i++) {
                obj.addAmount(1);
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 1000; i++) {
                obj.addAmount(1);
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total Bill: " + obj.total);
    }
}
