package Day2_Assignment;

import java.util.Scanner;

public class Currency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter INR amount: ");
        double inr = sc.nextDouble();

        System.out.println("1.USD 2.EUR");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: System.out.println("USD: " + (inr * 0.012)); break;
            case 2: System.out.println("EUR: " + (inr * 0.011)); break;
            default: System.out.println("Invalid");
        }

        sc.close();
    }
}