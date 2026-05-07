package Day1_Assignment;

import java.util.Scanner;

public class Divisible3or7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        if (num % 3 == 0 || num % 7 == 0)
            System.out.println("Divisible");
        else
            System.out.println("Not Divisible");

        sc.close();
    }
}
