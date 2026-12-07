
import java.util.Date;

class Books {

    public int BookId;
    public String BookName;
    public String BookAuthor;
    public String YearofPub;
    public float Price;
    public String Status;

    public Librarian librarian;
    public User user;

    void AddNewBooks() {
        System.out.println("New book added");
    }

    void DeleteBooks() {
        System.out.println("Book deleted");
    }

    void DisplayBookDetails() {
        System.out.println("Book ID: " + BookId);
        System.out.println("Book Name: " + BookName);
        System.out.println("Author: " + BookAuthor);
        System.out.println("Year: " + YearofPub);
        System.out.println("Price: " + Price);
        System.out.println("Status: " + Status);
    }

    void InquiryBook() {
        System.out.println("Book inquiry");
    }
}

class Librarian {

    public int Id;
    public String Name;

    public Books books;
    public Publisher publisher;
    public User user;

    void SearchBook(String name) {
        System.out.println("Searching for: " + name);
    }

    boolean VerifyMember(int id) {
        return id > 0;
    }

    void OrderBooks() {
        System.out.println("Books ordered");
    }

    void SellBooks() {
        System.out.println("Books sold");
    }
}

class Publisher {

    public int Id;
    public String Name;
    public String Address;
    public int PhoneNo;

    public Librarian librarian;

    void AddPub() {
        System.out.println("Publisher added");
    }

    void ModifyPub() {
        System.out.println("Publisher modified");
    }

    void DeletePub() {
        System.out.println("Publisher deleted");
    }

    void OrderStatus() {
        System.out.println("Checking order status");
    }
}

class User {

    public int UserID;
    public String UserName;
    public String UserAddress;
    public int PhoneNo;

    public Books books;
    public Librarian librarian;

    void ReturnBooks() {
        System.out.println("Books returned");
    }

    int PayFine(Date date) {
        return 0;
    }

    void AddNewUser() {
        System.out.println("New user added");
    }

    void DeleteUser() {
        System.out.println("User deleted");
    }

    void UpdateDetails() {
        System.out.println("User details updated");
    }

    void BookPurchase() {
        System.out.println("Book purchased");
    }
}

public class library {

    public static void main(String[] args) {

        Books b1 = new Books();

        b1.BookId = 101;
        b1.BookName = "Java Programming";
        b1.BookAuthor = "James Gosling";
        b1.YearofPub = "2020";
        b1.Price = 500;
        b1.Status = "Available";

        Librarian l1 = new Librarian();
        Publisher p1 = new Publisher();
        User u1 = new User();

        b1.DisplayBookDetails();

        l1.SearchBook("Java Programming");

        System.out.println("Member Verified: " + l1.VerifyMember(101));

        p1.AddPub();

        u1.BookPurchase();
        u1.ReturnBooks();
    }
}
