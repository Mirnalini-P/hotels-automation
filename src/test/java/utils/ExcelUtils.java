package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtils {

    private String filePath;

    public ExcelUtils(String filePath) {
        this.filePath = filePath;
    }

    public List<Object[]> getSearchData(String sheetName) throws IOException {

        List<Object[]> dataList = new ArrayList<>();

        FileInputStream file = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        Iterator<Row> rows = sheet.iterator();
        if (rows.hasNext()) rows.next(); // skip header

        while (rows.hasNext()) {
            Row row = rows.next();

            String mobile      = getCellValue(row.getCell(0));
            String hotel       = getCellValue(row.getCell(1));
            String checkIn     = getCellValue(row.getCell(2));
            String checkOut    = getCellValue(row.getCell(3));
            String nationality = getCellValue(row.getCell(4));

            // Skip row if mandatory data is missing
            if (mobile.isEmpty() || hotel.isEmpty() || checkIn.isEmpty() || checkOut.isEmpty()) {
                System.out.println("Skipping row for mobile " + mobile + " due to empty mandatory fields.");
                continue;
            }

            dataList.add(new Object[]{ mobile, hotel, checkIn, checkOut, nationality });
        }

        workbook.close();
        file.close();
        return dataList;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    // Convert Excel date to dd/MM/yyyy
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    return sdf.format(cell.getDateCellValue());
                } else {
                    // For numeric values like mobile numbers
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
}
