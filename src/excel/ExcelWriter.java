package excel;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class ExcelWriter {

    public static void main(String[] args) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Books");
            Row row0 = sheet.createRow(0);
            row0.createCell(0).setCellValue("Название");
            row0.createCell(1).setCellValue("Автор");
            row0.createCell(2).setCellValue("Год");
            Row row1 = sheet.createRow(1);
            row1.createCell(0).setCellValue("Java");
            row1.createCell(1).setCellValue("John");
            row1.createCell(2).setCellValue("2024");
            Row row2 = sheet.createRow(2);
            row2.createCell(0).setCellValue("Python");
            row2.createCell(1).setCellValue("Mike");
            row2.createCell(2).setCellValue("2023");
            FileOutputStream out = new FileOutputStream("src/excel/books.xlsx");
            workbook.write(out);
            out.close();
            workbook.close();
            System.out.println("Excel файл создан.");

        } catch (Exception e) {

            System.out.println("Ошибка записи Excel файла");

            e.printStackTrace();
        }
    }
}
