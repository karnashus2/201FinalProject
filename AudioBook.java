import java.util.ArrayList;
import java.util.List;


//AudioBook inherits fields and methods of Book
public class AudioBook extends Book {

    private int length;
    private static int totalLength;
    private double cost;

    public static List<AudioBook> audioBookList = new ArrayList<>();

    public AudioBook(String title, String author, String genre, int length) {
        super(title, author, genre);
        this.length = length;
        this.cost = length * 10.0;

        audioBookList.add(this);
        if(audioBookList.size()>3){
            audioBookList.remove(0);
        }
    }
    //polymorphism - changes the function of the parent methods form Book
    @Override
    public double getCost() {
        return cost;
    }
    @Override
    public int getLength() {
        return length;
    }
    @Override
    public int getPages(){
        return 0;
    }

    public static double getAvgLength(){
        if (audioBookList.size()==0) {
            return 0.0;
        }
        for(int i = 0; i < audioBookList.size(); i++){
            totalLength += audioBookList.get(i).getLength();
        }
        return totalLength/audioBookList.size();
    }
    @Override
    public String toString(){
        return (super.toString() + length + ", N/A" + ", audioBook");
    }
    public static void displayLastThreeAudio(){
        if(audioBookList.size()==0){
            System.out.println("There are no audio books");
        }
        else if (audioBookList.size()<4) {
            for (int i = 0; i < audioBookList.size(); i++) {
                System.out.println("Audio Book Title: " + audioBookList.get(i).getTitle() +
                        ", Author: " + audioBookList.get(i).getAuthor() +
                        ", Genre: " + audioBookList.get(i).getGenre() +
                        ", Cost: $" + String.format("%,.2f",audioBookList.get(i).getCost()) +
                        ", Length: " + audioBookList.get(i).getLength() +
                        ", Pages: N/A");
            }
        }else if(audioBookList.size()>4){
            for (int i = 0; i < 3; i++)
                System.out.println("Audio Book Title: " + audioBookList.get(i).getTitle() +
                        ", Author: " + audioBookList.get(i).getAuthor() +
                        ", Genre: " + audioBookList.get(i).getGenre() +
                        ", Cost: $" + String.format("%,.2f",audioBookList.get(i).getCost())+
                        ", Length: " + audioBookList.get(i).getLength() +
                        ", Pages: N/A");
        }
    }
}
