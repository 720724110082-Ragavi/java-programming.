class LibraryItem {
    static int count = 0;

    int id;
    String title;
    int year;

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        this(b.id, b.title, b.year, b.author, b.pages);
    }

    double lateFee(int days) {
        return days * 2.0;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        isRestricted = restricted;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days * 1.0;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        LibraryItem[] items = {
            new Book(1, "Java", 2024, "James", 300),

            new ReferenceBook(
                2, "Advanced Java", 2025,
                "John", 400, 2, true
            ),

            new Magazine(
                3, "Science", 2026, 10, "ABC"
            )
        };

        for (LibraryItem item : items) {
            System.out.println("\n----------------");
            item.display();

            if (item instanceof ReferenceBook) {
                System.out.println("Cannot be borrowed");
                System.out.println("Late Fee: 0");
            } else {
                System.out.println("Late Fee for 5 days: "
                                   + item.lateFee(5));
            }
        }

        System.out.println("\nTotal Library Items: "
                           + LibraryItem.count);
    }
}