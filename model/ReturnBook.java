package model;
import java.util.*;

public class ReturnBook implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Order> userOrders = db.getUserOrders(u.getName());
        
        if(userOrders.size() == 0){
            System.out.println("No borrowed books");
            return;
        }
        
        System.out.println("Your borrowed books:");
        for(int i = 0; i < userOrders.size(); i++){
            if(userOrders.get(i).getStatus().equals("Borrowed")){
                System.out.println((i+1) + ". " + userOrders.get(i).getBookName());
            }
        }
        
        System.out.println("Select book position to return");
        int pos = sc.nextInt();
        
        if(pos > 0 && pos <= userOrders.size()){
            Order order = userOrders.get(pos-1);
            order.setStatus("Returned");
            order.setReturnDate(new Date());
            System.out.println("Book returned successfully");
        } else {
            System.out.println("Invalid position");
        }
    }
    
}
