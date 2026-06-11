package utils;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;

public class CSVUtils {

    public static Object[][] getCSVData() throws Exception {

        CSVReader reader = new CSVReader(
                new FileReader("src/test/resources/loginData.csv"));

        List<Object[]> data = new ArrayList<>();

        String[] row;

        // Header skip
        reader.readNext();

        while ((row = reader.readNext()) != null) {

            System.out.println("Columns = " + row.length);

            for(String value : row) {
                System.out.println("Value = " + value);
            }

            data.add(row);
        }



        reader.close();

        return data.toArray(
                new Object[data.size()][]);
    }
}