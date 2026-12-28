package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;


public class NovelBook extends Book {
    private String genre;

    public NovelBook(String genre) {
        this.genre = genre;
    }

    public NovelBook(String isbn, String title, String author, boolean isAvailable, String genre) {
        super(isbn, title, author, isAvailable);
        this.genre = genre;
    }

    @Override
    public void displayBookDetails() {
        System.out.println("Novel Book- ISBN" + getIsbn() +
                ", Title:"+ getTitle()+ ", Author:"+ getAuthor()+ ", Genre:"+this.genre);
    }
}
