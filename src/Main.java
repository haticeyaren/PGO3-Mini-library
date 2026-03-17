public class Main {
    public static void main(String[] args) {
        Library library = new Library(10);
        Book b1 = new Book("Harry Potter", "Rowling", 500, true);
        Book b2 = new Book("The Hobbit", "Tolkien", 300, true);
        Book b3 = new Book("Java Basics", "Smith", 250, true);
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        Reader r1 = new Reader("Anna", "Nowak", "C001", 0);
        Reader r2 = new Reader("Jan", "Kowalski", "C002", 1);
        System.out.println("AVAILABLE BOOKS:");
        library.printAvailableBooks();
        System.out.println("Available books count: " + library.countAvailableBooks());
        System.out.println("\nBORROW OPERATION:");
        library.borrowBook("Harry Potter", r1);
        System.out.println("\nAVAILABLE BOOKS AFTER BORROW:");
        library.printAvailableBooks();
        System.out.println("\nRETURN OPERATION:");
        library.returnBook("Harry Potter", r1);
        System.out.println("\nAVAILABLE BOOKS AFTER RETURN:");
        library.printAvailableBooks();
        System.out.println("\nFIND BOOK:");
        Book foundBook = library.findBookByTitle("The Hobbit");
        if (foundBook != null) {
            foundBook.printInfo();
        }
    }
}

