package model;
import java.util.*;


public class Database {
     ArrayList<User> user = new ArrayList<User>();
     ArrayList<String> username  = new ArrayList<String>();
     ArrayList<Book> books = new ArrayList<Book>();
     ArrayList<Order> orders = new ArrayList<Order>();

      public void Adduser(User s){
        user.add(s);
        username.add(s.getName());

      }
       public  int login(int phonenumber, String email){
        int n = -1;
        for( User u : user){
            if(u.getPhonenumber() == phonenumber && u.getEmail().equals(email)){
                n = user.indexOf(u);
                break;
            }
        }
        return n;
       
       }
       public User getUser(int index){
        return user.get(index);
       }
       
       // Book management methods
       public void addBook(Book book){
           books.add(book);
           System.out.println("Book added successfully");
       }
       
       public void deleteBook(int index){
           if(index >= 0 && index < books.size()){
               books.remove(index);
               System.out.println("Book deleted successfully");
           } else {
               System.out.println("Invalid book index");
           }
       }
       
       public ArrayList<Book> getAllBooks(){
           return books;
       }
       
       public Book getBook(int index){
           if(index >= 0 && index < books.size()){
               return books.get(index);
           }
           return null;
       }
       
       public void deleteAllBooks(){
           books.clear();
           System.out.println("All books deleted successfully");
       }
       
       // Order management methods
       public void placeOrder(Order order){
           orders.add(order);
           System.out.println("Order placed successfully");
       }
       
       public ArrayList<Order> getAllOrders(){
           return orders;
       }
       
       public ArrayList<Order> getUserOrders(String userName){
           ArrayList<Order> userOrders = new ArrayList<Order>();
           for(Order order : orders){
               if(order.getUserName().equals(userName)){
                   userOrders.add(order);
               }
           }
           return userOrders;
       }
       
       public void deleteAllData(){
           books.clear();
           orders.clear();
           user.clear();
           username.clear();
           System.out.println("All data deleted successfully");
       }
    
}
