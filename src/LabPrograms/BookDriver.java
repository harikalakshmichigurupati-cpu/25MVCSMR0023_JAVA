package LabPrograms;
class Book {
    //Instance Variables
    int bookId;
    String bookName;
    String author;
    double price;
    //1.Default Constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "unknown";
        price = 0.0;
    }
    //2.Parameterized Constructor(4 parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }
    //3.Overloaded Constructor(2 parameters)
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
}
//4.Overloaded Constructor(3 parameters)
Book(int bookId, String bookName, String author) {
    this.bookId = bookId;
    this.bookName = bookName;
    this.author = author;
    this.price = 0.0;
}
//Display Method
    void display() {
        System.out.println("Book ID  :"+bookId);
        System.out.println("Book Name:"+bookName);
        System.out.println("Author   :"+author);
        System.out.println("Price    :"+price);
        System.out.println("------------------------");
    }
}
public class BookDriver {
    public static void main(String[] args) {
        //1.Calling default Constructor
        Book b1 = new Book();
        Book b2 = new Book(102,"Java programming","James",650.50);
        Book b3 = new Book(103,"Python Programming");
        Book b4 = new Book(104,"Effective Java","Joshua Bloch");

        //Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
