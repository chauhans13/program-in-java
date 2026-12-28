package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;

public interface Lendable {

    boolean lend(User user);
    void  returnBook(User user);
    boolean isAvailable();
}