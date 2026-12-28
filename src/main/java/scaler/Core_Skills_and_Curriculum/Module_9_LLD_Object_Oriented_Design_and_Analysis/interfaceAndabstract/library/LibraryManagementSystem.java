package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.interfaceAndabstract.library;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LibraryManagementSystem {

    private final List<Book> bookInventory;
    private final List<User> registeredUsers;


    public LibraryManagementSystem() {
        this.bookInventory = new ArrayList<>();
        this.registeredUsers = new ArrayList<>();
    }

    public void addBook(Book book){
        this.bookInventory.add(book);
    }

    public void registerUser(User user){
        this.registeredUsers.add(user);
    }

    public  List<Book> searchBooks(String criteria){
        final List<Book> searchedBooks = bookInventory.stream().filter(book -> book.getTitle().equalsIgnoreCase(criteria)
                || book.getAuthor().equalsIgnoreCase(criteria)).collect(Collectors.toList());
        return searchedBooks;
    }
    public List<Book> searchBooks(String criteria, String type) {
        List<Book> results = new ArrayList<>();
        for (Book book : bookInventory) {
            boolean matchesCriteria = book.getTitle().contains(criteria) || book.getAuthor().contains(criteria);
            boolean matchesType = (type.equals("TextBook") && book instanceof TextBook) ||
                    (type.equals("NovelBook") && book instanceof NovelBook);

            if (matchesCriteria && matchesType) {
                results.add(book);
            }
        }
        return results;
    }

    public void displayAllBooks() {
        System.out.println("\n=== All Books in Inventory ===");
        for (Book book : bookInventory) {
            book.displayBookDetails();
            System.out.println("Available: " + (book.getIsAvailable() ? "Yes" : "No"));
            System.out.println("----------");
        }
    }

    // Step 6.2: Display all users
    public void displayRegisteredUsers() {
        System.out.println("\n=== All Registered Users ===");
        for (User user : registeredUsers) {
            user.displayDashboard();
            System.out.println("Can borrow books: " + user.canBorrowBooks());
            System.out.println("----------");
        }
    }

    public void demonstrateSearching() {
        System.out.println("\n=== Search Demonstrations ===");

        // Search by title/author
        System.out.println("Books by 'Dr. Smith':");
        List<Book> smithBooks = searchBooks("Dr. Smith");
        for (Book book : smithBooks) {
            book.displayBookDetails();
        }

        // Search by type
        System.out.println("\nAll TextBooks:");
        List<Book> allTextbooks = searchBooks("", "TextBook");
        for (Book book : allTextbooks) {
            book.displayBookDetails();
        }
    }

}
