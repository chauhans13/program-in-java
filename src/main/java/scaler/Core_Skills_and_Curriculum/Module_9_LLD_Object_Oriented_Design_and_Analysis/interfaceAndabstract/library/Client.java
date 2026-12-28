package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;

public class Client {
    public static void main(String[] args) {

        LibraryManagementSystem library = new LibraryManagementSystem();

        // Step 3.1: Create and add books
        TextBook textBook1 = new TextBook("101", "Computer Science 101", "Dr. Smith",true,"Computer");
        NovelBook novelBook1 = new NovelBook("102", "Mystery of Java", "Arthur Doyle",true,"Core Java");
        TextBook textBook2 = new TextBook("103", "Algorithms", "Dr. Johnson",true,"Data structure");

        library.addBook(textBook1);
        library.addBook(novelBook1);
        library.addBook(textBook2);

        // Step 3.2: Create and register users
        Member member1 = new Member("Alice", "alice@example.com");
        Member member2 = new Member("Bob", "bob@example.com");
        Librarian librarian1 = new Librarian("Admin", "admin@library.com", "LIB001");

        library.registerUser(member1);
        library.registerUser(member2);
        library.registerUser(librarian1);

        // Step 3.3: Print details
        System.out.println("=== All Books ===");
        library.displayAllBooks();

        System.out.println("\n=== All Users ===");
        library.displayRegisteredUsers();

        // Step 4.1: Simulate lending
        System.out.println("\n=== Lending Simulation ===");
        boolean lendResult1 = textBook1.lend(member1);
        System.out.println("Lending Computer Science 101 to Alice: " +
                (lendResult1 ? "Success" : "Failed"));

      // Step 4.2: Test edge cases
       // Try to lend same book again
        boolean lendResult2 = textBook1.lend(member2);
        System.out.println("Lending Computer Science 101 to Bob: " +
                (lendResult2 ? "Success" : "Failed (expected, book already lent)"));

       // Try to exceed borrowing limit
        Member member3 = new Member("Charlie", "charlie@example.com");
       // Simulate borrowing 5 books
        for (int i = 0; i < Member.MAX_BORROW_LIMIT; i++) {
            TextBook tempBook = new TextBook("200" + i, "Temp Book " + i, "Temp Author",true,"");
            tempBook.lend(member3); // No need to actually add to library
        }
        boolean lendResult3 = novelBook1.lend(member3);
        System.out.println("Lending to Charlie who has max books: " +
                (lendResult3 ? "Success" : "Failed (expected, reached borrowing limit)"));


        //---------------------------


        // Step 5.1: Simulate returning
        System.out.println("\n=== Return Simulation ===");
        System.out.println("Before return - Computer Science 101 available: " + textBook1.getIsAvailable());
        textBook1.returnBook(member1);
        System.out.println("After return - Computer Science 101 available: " + textBook1.getIsAvailable());

         // Step 5.2: Verify can lend again
        boolean lendResult4 = textBook1.lend(member2);
        System.out.println("Lending Computer Science 101 to Bob after return: " +
                (lendResult4 ? "Success" : "Failed"));

        // Step 5.3: Test return functionality
        System.out.println("\nBook status before and after return:");
        NovelBook novelBook2 = new NovelBook("Return Test", "Test Author","",true,"");
        library.addBook(novelBook2);
    }
}
