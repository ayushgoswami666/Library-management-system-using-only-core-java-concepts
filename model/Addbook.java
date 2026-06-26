package model;
import java.util.*;

public class Addbook implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter book name");
        String name = sc.nextLine();
        System.out.println("Enter author name");
        String author = sc.nextLine();
        System.out.println("Enter publisher");
        String publisher = sc.nextLine();
        System.out.println("Enter address");
        String address = sc.nextLine();
        System.out.println("Enter status (Available/Not Available)");
        String status = sc.nextLine();
        System.out.println("Enter quantity");
        int qty = sc.nextInt();
        System.out.println("Enter price");
        double price = sc.nextDouble();
        System.out.println("Enter borrowed copies");
        int brwcopies = sc.nextInt();
        
        Book book = new Book(name, author, publisher, address, status, qty, price, brwcopies);
        db.addBook(book);
    }

    
}
