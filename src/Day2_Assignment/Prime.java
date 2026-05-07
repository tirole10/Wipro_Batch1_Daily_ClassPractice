package Day2_Assignment;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int i = 2;
        boolean prime = true;

        while (i <= n / 2) {
            if (n % i == 0) {
                prime = false;
                break;
            }
            i++;
        }

        if (n > 1 && prime)
            System.out.println("Prime");
        else
            System.out.println("Not Prime");

        sc.close();
    }
}
