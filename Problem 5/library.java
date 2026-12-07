class Book {

    String title;
    String author;

    Book(String title) {
        this.title = title;
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

public class library {
    public static void main(String[] args) {

        Book book1 = new Book("Java Programming");

        Book book2 = new Book("C++ Programming", "Bjarne Stroustrup");

        book1.display();
        book2.display();
    }
}