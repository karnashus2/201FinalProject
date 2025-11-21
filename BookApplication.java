import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.io.*;

public class BookApplication {

    private Scanner kb = new Scanner(System.in);

    public static void main(String[] args) throws InputMismatchException {

        BookApplication app = new BookApplication();
        app.run();
    }
    private void run() throws InputMismatchException {
        boolean run = true;

        while (run) {

            printMenu();

            String s1 = kb.nextLine().trim();
            int option;

            //Filter user inputs on loop
            try{
                option = Integer.parseInt(s1);
            }catch(Exception e){
                System.out.println("Invalid option");
                continue;
            }

            if (option < 0 || option > 12) {
                System.out.println("Invalid option");
                continue;
            }

            switch (option) {
                case 0:
                    addBook();
                    break;
                case 1:
                    removeBook();
                    break;
                case 2:
                    printLastSixBooks();
                    break;
                case 3:
                    AudioBook.displayLastThreeAudio();
                    break;
                case 4:
                    PrintedBook.displayLastThreePrinted();
                    break;
                case 5:
                    printAllBooks();
                    break;
                case 6:
                    totalCostOfBooks();
                    break;
                case 7:
                    printAvgPages();
                    break;
                case 8:
                    printAvgLength();
                    break;
                case 9:
                    try {
                        readFile();
                    } catch (IOException e) {
                        System.out.println("Error reading file: " + e.getMessage());
                    }
                    break;
                case 10:
                    writeFile();
                    break;
                case 11:
                    getNumGenre();
                    break;
                case 12:
                    run = false;
                    System.out.println("You are exiting the application.");
                    break;
            }
        }
    }


    private void printMenu() {
        String menu = """
                ==========================================|
                         Book Application Menu            |
                ==========================================|
                 0 - Add a new book                       |
                 1 - Remove a book                        |
                 2 - Display last six books               |
                 3 - Display last three audio books       |
                 4 - Display last three printed books     |
                 5 - Display all books                    |
                 6 - Display total cost of all books      |
                 7 - Display average number of pages      |
                     of all printed books                 |
                 8 - Display average length of all        |
                     audio books                          |
                 9 - Read a new file into the application |
                10 - Write the contents of the application|
                     into a new file                      |
                11 - Receive quantity by genre            |
                12 - Exit Application                     |
                ------------------------------------------|
                Enter a number on the display above:
                """;
        System.out.println(menu);
    }

    private void addBook() {
        Scanner input = new Scanner(System.in);
        System.out.print("""
                    Book type
                   1 - Audio Book
                   2 - Printed Book
                """);

        //
        int type = input.nextLine().charAt(0);
        type = type - '0';
        System.out.print("Title: ");
        String title = input.nextLine().trim();

        /*
        checking duplicates- if the title is in the app
        already, line is ignored. List updates every loop
        */
        List<Book> bookList = Book.getAllBooks();
        boolean flag = false;
        for (Book bookEx : bookList) {
            if (bookEx.getTitle().equalsIgnoreCase(title)) {
                flag = true;
                break;
            }
        }
        if (flag) {
            System.out.println("Book already exists!");
        }

        else {
            System.out.print("Author: ");
            String author = input.nextLine().trim();

            System.out.print("Genre: ");
            String genre = input.nextLine().trim();

            switch (type) {
                case 1:
                  System.out.print("Length: ");
                  int length = input.nextInt();
                  new AudioBook(title, author, genre, length);
                  System.out.println("New audiobook added to application.\n");
                  break;
                case 2:
                    System.out.print("Pages: ");
                    int pages = input.nextInt();
                    new PrintedBook(title, author, genre, pages);
                    System.out.println("New printed book added to application.\n");
                    break;
            }
        }
    }

    private void removeBook() {


        System.out.println("Title: ");
        String title = kb.nextLine();
        List<Book> bookList = Book.getAllBooks();
        Book toRemove = null;

        for (Book book : bookList) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                toRemove = book;
                break;
            }
        }
        if(toRemove == null) {
            System.out.println("Book not found.");
            return;
        }
        bookList.remove(toRemove);

        //updating sub-lists
        if (toRemove instanceof PrintedBook) {
            PrintedBook.printedBookList.remove(toRemove);
        } else if (toRemove instanceof AudioBook) {
            AudioBook.audioBookList.remove(toRemove);
        }

        System.out.print(title + " has succesfully been removed\n");
    }

    private void getNumGenre(){
        System.out.print("Enter Genre: ");
        String genre = kb.nextLine().trim();
        int count = 0;
        List<Book>  bookList = Book.getAllBooks();
        for(Book book : bookList){
            if(book.getGenre().equalsIgnoreCase(genre)){
                count++;
            }
        }
        System.out.println("Number of genres: " + count);
    }

    private void printLastSixBooks() {
        List<Book> bookList = Book.getAllBooks();
        if (bookList.isEmpty()) {
            System.out.println("There are no books in the application.");
            return;
        }
        bookList.getFirst().printLastSix();
    }

    private void totalCostOfBooks() {
        List<Book> bookList = Book.getAllBooks();
        if (bookList.isEmpty()) {
            System.out.println("There are no books in the application.");
            return;
        }
        double totalCost = bookList.getFirst().getTotalCost();
        System.out.println("Total cost: $" + String.format("%,.2f", totalCost));
    }

    private void printAllBooks() {
        List<Book> bookList = Book.getAllBooks();
        if (bookList.isEmpty()) {
            System.out.println("There are no books in the application.");
            return;
        }
        for (Book book : bookList) {
            System.out.println(book.toString());
        }
    }

    private void printAvgPages() {
        System.out.println("Average page count of printed books: "
                + PrintedBook.getAvgPages());
    }

    private void printAvgLength() {
        System.out.println("Average length of audio books: " +
                AudioBook.getAvgLength());
    }

    private void writeFile() {
        System.out.print("Enter the file name: ");
        String fileName = kb.nextLine();

        PrintWriter write = null;

        try {
            write = new PrintWriter(fileName);
            System.out.println("title,author,genre,cost,length,pages,booktype");    //print header line

            for (Book bookEx : Book.getAllBooks()) {
                if (bookEx.getClass() == AudioBook.class) {       //filter by class
                    write.printf("\"%s\",\"%s\",\"%s\",%.0f,%d,\"N/A\",audioBook\n",  //format string lines
                            bookEx.getTitle(), bookEx.getAuthor(), bookEx.getGenre(),
                            bookEx.getCost(), bookEx.getLength());
                } else if (bookEx.getClass() == PrintedBook.class) {
                    write.printf("\"%s\",\"%s\",\"%s\",%.0f,\"N/A\",%d,printedBook\n",
                            bookEx.getTitle(), bookEx.getAuthor(), bookEx.getGenre(),
                            bookEx.getCost(), bookEx.getPages());
                }
            }
            System.out.println("File has been loaded successfully.");
        } catch (IOException e) {     //catch bad files back to menu
            System.out.println("Error loading File." + e.getMessage());
        } finally {
            if (write != null) {
                write.close();
                System.out.println("File closed successfully.");
            }
        }
    }

    private void readFile() throws IOException {
        System.out.print("Please enter the file name: ");
        String fileName = kb.nextLine().trim();

        try (Scanner fileScan = new Scanner(new FileReader(fileName))) {

            if (!fileScan.hasNextLine()) {
                throw new IOException("Error:This file is empty...");
            }
            fileScan.nextLine();

            while (fileScan.hasNextLine()) {
                List<Book> BookList = Book.getAllBooks();
                String readLine = fileScan.nextLine().trim();
                if (readLine.isEmpty()) {
                    continue;
                }
                String[] split = readLine.split(",");

                //Use properly formatted input files, if they weren't they would
                // not be read
                if (split.length < 7) {
                    System.out.println("The line --- " + readLine +
                            " is not formatted properly and will " +
                            "not be entered into the app");
                    continue;
                }
                for (int i = 0; i < split.length; i++) {
                    split[i] = split[i].replace("\"", "").trim();
                }

                String title = split[0];
                String author = split[1];
                String genre = split[2];
                String length = split[4];
                String pages = split[5];
                String bookType = split[6];

                //Checking Duplicates
                boolean flag = false;
                for (Book bookEx : BookList) {
                    if (bookEx.getTitle().equalsIgnoreCase(title)) {
                        flag = true;
                        break;
                    }
                }
                if (flag) {
                    continue;
                }
                //Checking last (7th) string in line for type
                if (bookType.equalsIgnoreCase("printedbook")) {
                    int pageCount = 0;
                    if (!pages.equalsIgnoreCase("N/A")) {
                        pageCount = Integer.parseInt(pages);
                    }
                    new PrintedBook(title, author, genre, pageCount);

                } else if (bookType.equalsIgnoreCase("audiobook"))  {
                    int minutes = 0;
                    if (!length.equalsIgnoreCase("N/A")) {
                        minutes = Integer.parseInt(length);
                    }
                    new AudioBook(title, author, genre, minutes);
                }
            }
            System.out.println("The file was read successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!" + e.getMessage() + "\n");
        }
    }

}
