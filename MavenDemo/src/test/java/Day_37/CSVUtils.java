package Day_37;


import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVUtils {

    public static Object[][] getCSVData() throws Exception {

        CSVReader reader =
                new CSVReader(
                        new FileReader(
                                "src/test/resources/loginData.csv"));

        List<Object[]> data =
                new ArrayList<>();

        String[] row;

        reader.readNext();

        while((row = reader.readNext()) != null) {
            data.add(row);
        }

        reader.close();

        return data.toArray(
                new Object[data.size()][]);
    }
}
