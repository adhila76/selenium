package selenium_project;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class write_excel {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
String filepath="C:\\Users\\acer\\OneDrive\\Desktop\\writedata.xlsx";

XSSFWorkbook workbook = new XSSFWorkbook();

XSSFSheet sheet = workbook.createSheet("Sheet1");

// Sample data to write (headers + data rows)

String[][] data = {

    {"Username", "Password", "Message"}, // Header row

    {"user1", "pass1", "Hello from user1"},

    {"user2", "pass2", "Hello from user2"},

    {"user3", "pass3", "Hello from user3"}

};

// Writing data to the sheet

for (int i = 0; i < data.length; i++) {

    XSSFRow row = sheet.createRow(i);

    for (int j = 0; j < data[i].length; j++) {

        XSSFCell cell = row.createCell(j);

        cell.setCellValue(data[i][j]); // Set cell value

    }

}

// Write the output to the file

try (FileOutputStream fileOut = new FileOutputStream(new File(filepath))) {

    workbook.write(fileOut);

    System.out.println("Excel file written successfully: " + filepath);

} catch (IOException e) {

    e.printStackTrace();

}

// Close the workbook

try {

    workbook.close();

} catch (IOException e) {

    e.printStackTrace();

}
}
}