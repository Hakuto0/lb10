package excel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelReader {

    public static void main(String[] args) {

        try {

            FileInputStream file = new FileInputStream("src/excel/books.xlsx");

            Workbook workbook = new XSSFWorkbook(file);

            Sheet sheet = workbook.getSheet("Books");

            if (sheet == null)
            {

                System.out.println("Лист не найден.");

                return;
            }

            for (Row row : sheet)
            {

                for (Cell cell : row)
                {

                    System.out.print(cell.toString() + " ");
                }

                System.out.println();
            }

            workbook.close();
            file.close();

        } catch (Exception e)
        {

            System.out.println("Ошибка чтения Excel файла");

            e.printStackTrace();
        }
    }
}