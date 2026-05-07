package FileHandling;

import java.io.*;

public class IO_ex {

	public static void main(String[] args) {
		try {
			FileWriter fw = new FileWriter("Prachi.txt");
			fw.write("Hello Java IO \n");
			fw.write("This file is created by Java Program");
			fw.close();
			
			System.out.print("File written successfully");
			
			BufferedReader br = new BufferedReader(new FileReader("Prachi.txt"));
			
			String line;
			
			System.out.println("\nReading file:");
			
			while((line = br.readLine())!=null) {
				System.out.print(line);
			}
			br.close();
		} catch(IOException e) {
			System.out.println("Error occurred: " + e.getMessage());
		}

	}

}
