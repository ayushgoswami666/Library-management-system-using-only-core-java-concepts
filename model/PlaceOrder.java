package model;
import java.util.*;

public class PlaceOrder implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = db.getAllBooks();
        
        if(books.size() == 0){
            System.out.println("No books available");
            return;
        }
        
        System.out.println("Select book position to order");
        int pos = sc.nextInt();
        
        if(pos > 0 && pos <= books.size()){
            Order order = new Order(u.getName(), books.get(pos-1).getName(), "Pending");
            db.placeOrder(order);
        } else {
            System.out.println("Invalid position");
        }
    }
    
}
