package AutomatioQA.AutomationQA;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {
    public static void main(String[] args) {
        String excelFilePath = "EmployeeData.xlsx";

        try (FileInputStream fis = new FileInputStream(new File(excelFilePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            // Get the first sheet (index 0)
            Sheet sheet = workbook.getSheetAt(0);

            // Iterate through rows
            for (Row row : sheet) {
                // Iterate through cells in the row
                for (Cell cell : row) {
                    // Format and print cell value
                    switch (cell.getCellType()) {
                        String value = "";
                        case STRING -> System.out.print(cell.getStringCellValue() + "\t\t");
                        case NUMERIC -> System.out.print(cell.getNumericCellValue() + "\t\t");
                        case BOOLEAN -> System.out.print(cell.getBooleanCellValue() + "\t\t");
                        default -> System.out.print(" \t\t");
                    }
                }
                System.out.println(); // New line after each row
            }

        } catch (IOException e) {
            System.err.println("Error reading the Excel file: " + e.getMessage());
        }
    }
}
