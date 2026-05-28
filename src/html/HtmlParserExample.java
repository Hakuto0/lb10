package html;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.FileWriter;

public class HtmlParserExample {

    public static void main(String[] args) {

        int attempts = 3;

        while (attempts > 0) {

            try {

                Document document = Jsoup.connect("https://itlearn.ru/first-steps").get();

                Elements links = document.select("a");

                FileWriter writer = new FileWriter("src/html/links.txt");

                for (Element link : links)
                {

                    String url = link.absUrl("href");
                    System.out.println(url);
                    writer.write(url + "\n");
                }

                writer.close();
                System.out.println("\nДанные сохранены.");
                break;

            } catch (Exception e)
            {

                attempts--;

                System.out.println("Ошибка подключения. Осталось попыток: " + attempts);

                if (attempts == 0)
                {

                    System.out.println("Не удалось подключиться.");
                }
            }
        }
    }
}
