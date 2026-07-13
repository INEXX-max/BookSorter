package BookSorter;
import  java.util.*;
public class Main {
    public static  void main(String []args){

        List<Book> myLibary = BookDataSet.getBooks();

        System.out.print("Sitemde toplam "+myLibary.size()+" tane kitap var.");

        System.out.println("--- KİTAP İSMİNE GÖRE SIRALAMA (A'dan Z'ye) ---");

            TreeSet<Book> byName=new TreeSet<>();

            byName.addAll(myLibary);

            for (Book book : byName){
                System.out.println(book);
            }
        System.out.println("\n--- SAYFA SAYISINA GÖRE SIRALAMA (Azdan Çoğa) ---");

        // TreeSet'e diyoruz ki: "Varsayılan isme göre sıralama kuralını (Comparable) unut.
        // Sana yeni bir sıralayıcı (Comparator) veriyorum, sayfa sayısına göre diz."
        TreeSet<Book> byPage = new TreeSet<>(new PageComparator());

        // Bütün listeyi tek seferde bu yeni kuralı olan Set'e boşaltıyoruz
        byPage.addAll(myLibary);

        for (Book book : byPage) {
            System.out.println(book);






    }
}}

