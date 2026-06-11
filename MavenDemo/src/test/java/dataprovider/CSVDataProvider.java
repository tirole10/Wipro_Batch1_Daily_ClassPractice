package dataprovider;

import org.testng.annotations.DataProvider;

import utils.CSVUtils;

public class CSVDataProvider {

    @DataProvider(name = "csvData")
    public Object[][] getData() throws Exception {

        return CSVUtils.getCSVData();
    }
}