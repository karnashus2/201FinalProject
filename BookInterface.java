import java.util.List;

public interface BookInterface {
    /** This Interface will model three methods: Print previous 6
     * books, return the number of books in a given genre, and return
     * the total cost of all books.
     */
    /* Prints the last six books in the application by
    iterating through the last six elements of the Book list
    */
    default void printLastSix(){
        List<Book> Books = Book.getAllBooks();
        int s = Books.size();
        int start = Math.max(0, s - 6);
        if(s==0){
            System.out.println("\tThere are currently no books in the application");
            return;
        }
        for(int i = start; i <s ; i++) {
            System.out.println(Books.get(i).toString());
        }
    }
    // Return the cost (double) of all books
    double getTotalCost();

    // Return the number of books in an input genre
    int getBooksPerGenre(String genre);
}
