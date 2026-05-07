package Day10_Assignment;

import java.io.*;

public class ReadJavaLines {
    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("Prachi.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                if (line.contains("Java")) {
                    System.out.println(line);
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
