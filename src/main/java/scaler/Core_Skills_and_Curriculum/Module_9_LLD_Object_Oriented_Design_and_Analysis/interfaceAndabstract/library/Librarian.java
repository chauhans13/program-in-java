package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;


public class Librarian extends  User{

    private final String employeeNumber;

    public Librarian(String employeeNumber) {
        super();
        this.employeeNumber = employeeNumber;
    }

    public Librarian(String employeeNumber, String name, String contactInfo) {
        super(name, contactInfo);
        this.employeeNumber = employeeNumber;
    }

    @Override
    public void displayDashboard() {
        System.out.println("Librarain Dashboard");
        System.out.println("Employee Number =" +this.employeeNumber);
    }

    @Override
    public boolean canBorrowBooks() {
        return true;
    }

    public void addNewBook(Book book){

    }
    public void removeBook(Book book){

    }
}
