package Day10_Assignment;

import java.io.*;

public class CountWord {
    public static void main(String[] args) {

        String targetWord = "Java";
        int count = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader("Prachi.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");

                for (String word : words) {
                    if (word.equalsIgnoreCase(targetWord)) {
                        count++;
                    }
                }
            }

            br.close();

            System.out.println("Occurrences of '" + targetWord + "': " + count);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
