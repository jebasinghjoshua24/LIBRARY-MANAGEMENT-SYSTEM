public class Library {
    private Book[] books;
    private int count;

    public Library(int size) {
        books = new Book[size];
        count = 0;
    }

    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Library is full!");
        }
    }

    public void showBooks() {
        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }

    public void issueBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId() == id && !books[i].isIssued()) {
                books[i].issueBook();
                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book not found or already issued.");
    }

    public void returnBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId() == id && books[i].isIssued()) {
                books[i].returnBook();
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid return request.");
    }
}
