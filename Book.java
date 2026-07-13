package BookSorter;
import java.util.*;

public class Book implements Comparable<Book>{
    private String bookName;
    private int pageCount;
    private String authorName;
    private int publisherYear;


    public Book(String name, int pageCount, String authorName, int publishYear) {
        this.bookName = name;
        this.pageCount = pageCount;
        this.authorName = authorName;
        this.publisherYear = publishYear;
    }
    public String getName() { return bookName; }
    public int getPageCount() { return pageCount; }
    public String getAuthorName() { return authorName; }
    public int getPublishYear() { return publisherYear; }

    @Override
    public int compareTo(Book otherBook){
        return  this.bookName.compareTo(otherBook.getName());
    }
    @Override
    public String toString() {
        return "Kitap Adı: " + bookName + " | Yazar: " + authorName + " | Sayfa: " + pageCount + " | Yıl: " + publisherYear;
    }



}
