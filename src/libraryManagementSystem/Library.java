package libraryManagementSystem;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {

        books.add(book);
        System.out.println("Book Added Successfully.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("Library is Empty.");
            return;
        }

        for (Book b : books) {

            System.out.println("----------------------");
            System.out.println(b);
        }
    }

    public void searchBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {
                System.out.println(b);
                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public void issueBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {

                if (b.isIssued()) {
                    System.out.println("Book Already Issued.");
                } else {
                    b.issueBook();
                    System.out.println("Book Issued Successfully.");
                }
                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public void returnBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {

                if (!b.isIssued()) {
                    System.out.println("Book Already Available.");
                } else {
                    b.returnBook();
                    System.out.println("Book Returned Successfully.");
                }
                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public void deleteBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {

                books.remove(b);
                System.out.println("Book Deleted Successfully.");
                return;
            }
        }

        System.out.println("Book Not Found.");
    }
}