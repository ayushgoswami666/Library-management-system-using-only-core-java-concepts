package model;
import java.util.*;

public class BorrowBook implements IOOperation  {
    @Override
    public void oper(Database db,User u) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Order> userOrders = db.getUserOrders(u.getName());
        
        if(userOrders.size() == 0){
            System.out.println("No pending orders");
            return;
        }
        
        System.out.println("Your pending orders:");
        for(int i = 0; i < userOrders.size(); i++){
            if(userOrders.get(i).getStatus().equals("Pending")){
                System.out.println((i+1) + ". " + userOrders.get(i).getBookName());
            }
        }
        
        System.out.println("Select order position to borrow");
        int pos = sc.nextInt();
        
        if(pos > 0 && pos <= userOrders.size()){
            Order order = userOrders.get(pos-1);
            order.setStatus("Borrowed");
            order.setBorrowDate(new Date());
            System.out.println("Book borrowed successfully");
        } else {
            System.out.println("Invalid position");
        }
    }
    
}
