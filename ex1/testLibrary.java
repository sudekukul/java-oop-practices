package example;

import java.util.ArrayList;

public class testLibrary {

   private static void borrowBookByTitle(ArrayList<Library> books, String searchTitle) {
        boolean found = false;
        for (Library book : books) {
            if (book.getTitle().equalsIgnoreCase(searchTitle)) {
                book.borrowBook();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book titled '" + searchTitle + "' was not found.");
        }
    }

    public static void main(String[] args) {
        ArrayList<Library> books = new ArrayList<>();
        books.add(new Library("Clean Code", "Robert C. Martin"));
        books.add(new Library("Effective Java", "Joshua Bloch"));
        books.add(new Library("Design Patterns", "Erich Gamma"));
        
        borrowBookByTitle(books, "Effective Java");
        borrowBookByTitle(books, "Effective Java");
        borrowBookByTitle(books, "Unknown Book");
        books.get(1).returnBook();
        
        System.out.println("\nUpdated book list:");
        for (Library book : books) {
            System.out.println(book);
        }

    }

    

}
