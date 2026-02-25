import java.util.ArrayList;
import java.util.Scanner;

// Book class
class Book {

    String title;
    String author;
    String ISBN;
    boolean availability;

    public Book(String title, String author, String ISBN, boolean availability) {

        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.availability = availability;

    }
}


// Library class
class Library {

    ArrayList<Book> books;   // FIXED (Generic)

    public Library() {

        books = new ArrayList<>();

    }


    public void addBook(Book book) {

        books.add(book);
        System.out.println("Book added successfully.\n");

    }


    public void removeBook(String ISBN) {

        boolean found = false;

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).ISBN.equals(ISBN)) {

                books.remove(i);

                found = true;

                System.out.println("Book removed successfully.\n");

                break;

            }

        }

        if (!found) {

            System.out.println("Book not found.\n");

        }

    }


    public void displayBooks() {

        if (books.isEmpty()) {

            System.out.println("No books in library.\n");
            return;

        }

        for (Book book : books) {

            System.out.println("Title: " + book.title);
            System.out.println("Author: " + book.author);
            System.out.println("ISBN: " + book.ISBN);
            System.out.println("Availability: " + book.availability);
            System.out.println("-------------------");

        }

    }

}



// Main class
public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Library library = new Library();


        while (true) {

            System.out.println("\n===== Library Menu =====");

            System.out.println("1. Add Book");

            System.out.println("2. Remove Book");

            System.out.println("3. Display Books");

            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            scanner.nextLine();


            switch (choice) {

                case 1:

                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter ISBN: ");
                    String ISBN = scanner.nextLine();

                    System.out.print("Availability (true/false): ");
                    boolean availability = scanner.nextBoolean();

                    library.addBook(new Book(title, author, ISBN, availability));

                    break;


                case 2:

                    System.out.print("Enter ISBN to remove: ");

                    String removeISBN = scanner.nextLine();

                    library.removeBook(removeISBN);

                    break;


                case 3:

                    library.displayBooks();

                    break;


                case 4:

                    System.out.println("Exiting...");

                    scanner.close();

                    return;


                default:

                    System.out.println("Invalid choice");

            }

        }

    }

}
