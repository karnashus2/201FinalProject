import java.util.List;
import java.util.ArrayList;

//PrintedBook inherits fields and methods of Book
public class PrintedBook extends Book{
    private int pages;
    private static int totalPages;
    private double cost;

    public static List<PrintedBook> printedBookList = new ArrayList<>();

    //Inheritance used for fields from superclass
    public PrintedBook(String title, String author, String genre, int pages){
        super(title, author, genre);
        this.pages = pages;
        this.cost = pages * 5.0;

        printedBookList.add(this);
        if(printedBookList.size()>3){
            printedBookList.remove(0);
        }
    }
    public static List<PrintedBook> getPrinted() {return printedBookList;}

    //polymorphism - changes the function of the parent methods form Book
    @Override
    public double getCost(){
        return cost;
    }
    @Override
    public int getPages() {
        return pages;
    }
    @Override
    public int getLength() {
        return 0;
    }

    public static double getAvgPages(){
        if (printedBookList.size()==0){
            return 0.0;
        }
        for(int i = 0; i < printedBookList.size(); i++){
            totalPages += printedBookList.get(i).getPages();
        }
        return totalPages/printedBookList.size();
    }
    public void setPages(int pages) {
        this.pages = pages;
    }
    @Override
    public String toString(){
        return (super.toString() + "N/A, " + pages + ", printedBook");
    }
    public static void displayLastThreePrinted(){
        if(printedBookList.size()==0){
            System.out.println("There are no printed books");
            return;
        }
        else if (printedBookList.size()<4) {
            for (int i = 0; i < printedBookList.size(); i++) {
                System.out.println("Printed Book Title: " + printedBookList.get(i).getTitle() +
                        ", Author: " + printedBookList.get(i).getAuthor() +
                        ", Genre: " + printedBookList.get(i).getGenre()
                        + ", Cost: $" + String.format("%,.2f",printedBookList.get(i).getCost()) +
                        ", Length: N/A"+ ", Pages: " + printedBookList.get(i).getPages());
            }
        }else if(printedBookList.size()>4){
            for (int i = 0; i < 3; i++)
                System.out.println("Printed Book Title: " + printedBookList.get(i).getTitle() +
                        ", Author: " + printedBookList.get(i).getAuthor() +
                        ", Genre: " + printedBookList.get(i).getGenre() +
                        ", Cost: $" + String.format("%,.2f",printedBookList.get(i).getCost()) +
                        ", Length: N/A"+", Pages: " + printedBookList.get(i).getPages());
        }
    }
}

