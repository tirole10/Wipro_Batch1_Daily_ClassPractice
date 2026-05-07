package Day10_Assignment;

import java.io.*;
import java.util.*;

public class AppendToFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text to append:");
        String input = sc.nextLine();

        try {
            FileWriter fw = new FileWriter("Prachi.txt", true); 
            fw.write(input + "\n");
            fw.close();

            System.out.println("Data appended successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
