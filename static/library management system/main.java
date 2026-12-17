class Library {
    static int totalBooks = 0;

    int ISBN;
    String title;
    String author;

    static {
        System.out.println("Library System Ready");
    }

    Library(int ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    public static void main(String[] args) {
        Library b1 = new Library(101, "Java", "James");
        Library b2 = new Library(102, "Python", "Guido");
        Library b3 = new Library(103, "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Total Books: " + totalBooks);
    }
}