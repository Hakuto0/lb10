package xml;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import java.io.File;

public class XmlParser {

    private static final String FILE_PATH = "src/xml/books.xml";

    public static void main(String[] args) {

        try {

            File file = new File(FILE_PATH);
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(file);
            document.getDocumentElement().normalize();
            System.out.println("Корневой элемент: " + document.getDocumentElement().getNodeName());
            System.out.println("\nВсе книги:\n");

            printBooks(document);

            addBook(document, "Java Programming", "John Smith", "2024");
            System.out.println("\nПосле добавления:\n");
            printBooks(document);
            System.out.println("\nПоиск по автору:\n");
            findBooksByAuthor(document, "Лев Толстой");
            deleteBook(document, "Мастер и Маргарита");
            System.out.println("\nПосле удаления:\n");
            printBooks(document);
            saveDocument(document);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void printBooks(Document document) {

        NodeList nodeList = document.getElementsByTagName("book");

        for (int i = 0; i < nodeList.getLength(); i++) {

            Node node = nodeList.item(i);

            if (node.getNodeType() == Node.ELEMENT_NODE) {

                Element element = (Element) node;
                String title = element.getElementsByTagName("title").item(0).getTextContent();
                String author = element.getElementsByTagName("author").item(0).getTextContent();
                String year = element.getElementsByTagName("year").item(0).getTextContent();
                System.out.println("Название: " + title);
                System.out.println("Автор: " + author);
                System.out.println("Год: " + year);
                System.out.println();
            }
        }
    }

    public static void addBook(Document document, String title, String author, String year) {

        Element root = document.getDocumentElement();
        Element book = document.createElement("book");
        Element titleElement = document.createElement("title");
        titleElement.appendChild(document.createTextNode(title));
        Element authorElement = document.createElement("author");
        authorElement.appendChild(document.createTextNode(author));
        Element yearElement = document.createElement("year");
        yearElement.appendChild(document.createTextNode(year));
        book.appendChild(titleElement);
        book.appendChild(authorElement);
        book.appendChild(yearElement);
        root.appendChild(book);
    }

    public static void findBooksByAuthor(Document document, String authorName) {

        NodeList nodeList = document.getElementsByTagName("book");

        for (int i = 0; i < nodeList.getLength(); i++) {

            Element element = (Element) nodeList.item(i);

            String author = element.getElementsByTagName("author").item(0).getTextContent();

            if (author.equalsIgnoreCase(authorName)) {

                String title = element.getElementsByTagName("title").item(0).getTextContent();
                System.out.println("Найдена книга: " + title);
            }
        }
    }

    public static void deleteBook(Document document, String titleName) {

        NodeList nodeList = document.getElementsByTagName("book");

        for (int i = 0; i < nodeList.getLength(); i++) {

            Element element = (Element) nodeList.item(i);

            String title = element.getElementsByTagName("title").item(0).getTextContent();

            if (title.equalsIgnoreCase(titleName)) {

                element.getParentNode().removeChild(element);
                System.out.println("Удалена книга: " + titleName);

                break;
            }
        }
    }

    public static void saveDocument(Document document) throws Exception {

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        DOMSource source = new DOMSource(document);
        StreamResult result = new StreamResult(new File(FILE_PATH));
        transformer.transform(source, result);
    }
}
