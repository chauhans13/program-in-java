package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;


public class Member extends User {

    private int borrowedBooksCount;

     final static int MAX_BORROW_LIMIT = 5;

    public Member() {
        super();
    }
    public Member(String name, String contactInfo) {
        super(name, contactInfo);
    }
    @Override
    public void displayDashboard() {
        System.out.println("Member Dashboard");
        System.out.println("Books Borrowed = " +this.borrowedBooksCount);
    }

    @Override
    public boolean canBorrowBooks() {
        return this.borrowedBooksCount <= MAX_BORROW_LIMIT;
    }
}
