package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;


public class TextBook extends Book {
    private String subject;
    private int edition;

    @Override
    public void displayBookDetails() {
        System.out.println("Text Book- ISBN" + getIsbn() +
                ", Title:"+ getTitle()+ ", Author:"+ getAuthor()+ ", Subject:"+this.subject);

    }

    public TextBook(String subject) {
        this.subject = subject;
    }

    public TextBook(String isbn, String title, String author, boolean isAvailable, String subject) {
        super(isbn, title, author, isAvailable);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getEdition() {
        return edition;
    }

    public void setEdition(int edition) {
        this.edition = edition;
    }
}
