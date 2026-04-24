package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ExcelUtils {

    // ✅ Excel Path
    static String path =
            "D:\\MavenProject\\maven-project\\screenShort\\TestData\\TestData2.xlsx";

    // ================= READ DATA =================
    public static String getData(String sheetName, int row, int cell)
            throws Exception {

        FileInputStream fis = new FileInputStream(path);

        Workbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheet(sheetName);

        // ✅ Safety Check
        if (sheet == null) {
            throw new RuntimeException("Sheet not found: " + sheetName);
        }

        Row r = sheet.getRow(row);
        Cell c = r.getCell(cell);

        DataFormatter formatter = new DataFormatter();

        String value = formatter.formatCellValue(c);

        workbook.close();
        fis.close();

        return value;
    }

    // ================= WRITE DATA =================
    public static void setData(String sheetName,
                               int row,
                               int cell,
                               String data) throws Exception {

        FileInputStream fis = new FileInputStream(path);

        Workbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheet(sheetName);

        if (sheet == null) {
            sheet = workbook.createSheet(sheetName);
        }

        Row r = sheet.getRow(row);
        if (r == null)
            r = sheet.createRow(row);

        Cell c = r.getCell(cell);
        if (c == null)
            c = r.createCell(cell);

        c.setCellValue(data);

        FileOutputStream fos = new FileOutputStream(path);

        workbook.write(fos);

        workbook.close();
        fis.close();
        fos.close();
    }
}