package Day_37;

import org.testng.annotations.DataProvider;

public class CSVDataProvider {

    @DataProvider(name="csvData")
    public Object[][] getData() throws Exception {

        return CSVUtils.getCSVData();
    }
}