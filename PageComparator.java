package BookSorter;
import java.util.*;
public class PageComparator  implements Comparator<Book>{
    @Override
    public int compare(Book b1,Book b2){
        return Integer.compare(b1.getPageCount(),b2.getPageCount());
    }



}
