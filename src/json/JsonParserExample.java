package json;

import java.io.FileReader;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileWriter;
import java.util.Iterator;

public class JsonParserExample {

    private static final String FILE_PATH = "src/json/books.json";

    public static void main(String[] args) {

        try {

            JSONParser parser = new JSONParser();
            Object object = parser.parse(new FileReader(FILE_PATH));
            JSONObject jsonObject = (JSONObject) object;
            JSONArray books = (JSONArray) jsonObject.get("books");
            System.out.println("Все книги:\n");
            books.forEach(System.out::println);
            System.out.println("\nПоиск по автору:\n");
            books.stream().filter(book -> ((JSONObject) book).get("author").equals("John Doe")).forEach(System.out::println);

            JSONObject newBook = new JSONObject();

            newBook.put("title", "C++");
            newBook.put("author", "Alex");
            newBook.put("year", "2024");
            books.add(newBook);
            System.out.println("\nПосле добавления:\n");
            books.forEach(System.out::println);
            Iterator iterator = books.iterator();

            while (iterator.hasNext()) {

                JSONObject book = (JSONObject) iterator.next();

                if (book.get("title").equals("Python"))
                {
                    iterator.remove();
                }
            }

            System.out.println("\nПосле удаления:\n");
            books.forEach(System.out::println);
            FileWriter writer = new FileWriter(FILE_PATH);
            writer.write(jsonObject.toJSONString());
            writer.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
