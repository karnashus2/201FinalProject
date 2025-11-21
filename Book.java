import java.util.ArrayList;
import java.util.List;

public abstract class Book implements BookInterface {
    // private field variables encapsulated in the getter/setters, also overridden in
    // subclasses as protected variables
    protected String title;
    protected String author;
    protected String genre;
    protected double cost;

    //This list tracks all books currently loaded into the application
    public static List<Book> allBooks = new ArrayList<>();

    // This Constructor accepts the private fields as arguments and adds book object to list
    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        allBooks.add(this);
    }
    // Getters - accessing hidden data
    //encapsulation and polymorphism- behave differently in AudioBook and PrintedBook
    //Example of runtime polymorphism
    public String getTitle() {return title;}
    public String getAuthor() {return author;}
    public String getGenre() {return genre;}

    //
    public static List<Book> getAllBooks() {return allBooks;}

    //Will be overridden in subclasses due to different equations for cost
    public double getCost(){return cost;}
    public abstract int getLength();
    public abstract int getPages();

    //
    @Override
    public double getTotalCost(){
        double count = 0.0;
        for(Book book : allBooks){
            count += book.getCost();
        }return count;}
    @Override
    public int getBooksPerGenre(String genre){
        int count = 0;
        for (Book book : allBooks){
            if(book.getGenre().equalsIgnoreCase(genre)){
                count++;}
        }return count;}

    //Setters-accessing hidden data
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }


    //toString will be overridden in subclasses (polymorphism)
    public String toString() {

        return "\"" + title + "\", \"" + author + "\", \"" + genre + "\", $" + String.format("%,.2f", getCost()) +", ";
    }
}
