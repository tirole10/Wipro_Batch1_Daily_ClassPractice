package Day1_Assignment;

import java.util.Scanner;

public class Loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age and salary: ");
        int age = sc.nextInt();
        int salary = sc.nextInt();

        if (age >= 21 && salary >= 25000)
            System.out.println("Eligible for Loan");
        else
            System.out.println("Not Eligible");

        sc.close();
    }
}