package BookSorter;
import java.util.*;
public class BookDataSet {
    public static List<Book> getBooks(){
        List<Book> books = new ArrayList<>();
        books.add(new Book("Yüzüklerin Efendisi", 1024, "J.R.R. Tolkien", 1954));
        books.add(new Book("Simyacı", 188, "Paulo Coelho", 1988));
        books.add(new Book("Suç ve Ceza", 687, "Dostoyevski", 1866));
        books.add(new Book("1984", 328, "George Orwell", 1949));
        books.add(new Book("Hayvan Çiftliği", 152, "George Orwell", 1945));
        books.add(new Book("Sefiller", 1462, "Victor Hugo", 1862));
        books.add(new Book("Dönüşüm", 80, "Franz Kafka", 1915));
        books.add(new Book("Körlük", 336, "José Saramago", 1995));
        books.add(new Book("Satranç", 85, "Stefan Zweig", 1941));
        books.add(new Book("Küçük Prens", 96, "Antoine de Saint-Exupéry", 1943));
        books.add(new Book("Zamanın Kısa Tarihi", 256, "Stephen Hawking", 1988));
        books.add(new Book("Nutuk", 600, "Mustafa Kemal Atatürk", 1927));

        return books;

    }

}
