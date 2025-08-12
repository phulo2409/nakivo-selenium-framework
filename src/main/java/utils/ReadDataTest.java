package utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.testng.annotations.DataProvider;

import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ReadDataTest {

    @DataProvider(name = "loginData")
    public static Iterator<Object[]> loginData() throws Exception {
        List<Object[]> data = new ArrayList<>();
        Reader in = new FileReader("datatest/loginFile.csv");
        Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(in);
        for (CSVRecord record : records) {
            data.add(new Object[]{record.get("username"), record.get("password")});
        }
        return data.iterator();
    }
}