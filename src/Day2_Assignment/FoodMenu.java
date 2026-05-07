package Day2_Assignment;

import java.util.Scanner;

public class FoodMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter item number: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: System.out.println("Burger - 100"); break;
            case 2: System.out.println("Pizza - 200"); break;
            case 3: System.out.println("Pasta - 150"); break;
            default: System.out.println("Invalid");
        }

        sc.close();
    }
}
