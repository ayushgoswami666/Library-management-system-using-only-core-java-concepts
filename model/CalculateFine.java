package model;
import java.util.*;

public class CalculateFine implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Order> userOrders = db.getUserOrders(u.getName());
        
        if(userOrders.size() == 0){
            System.out.println("No orders");
            return;
        }
        
        System.out.println("Your borrowed books:");
        for(int i = 0; i < userOrders.size(); i++){
            if(userOrders.get(i).getStatus().equals("Borrowed")){
                System.out.println((i+1) + ". " + userOrders.get(i).getBookName());
            }
        }
        
        System.out.println("Select book position to calculate fine");
        int pos = sc.nextInt();
        
        if(pos > 0 && pos <= userOrders.size()){
            Order order = userOrders.get(pos-1);
            Date today = new Date();
            long daysOverdue = (today.getTime() - order.getBorrowDate().getTime()) / (1000 * 60 * 60 * 24);
            // Fine of 10 per day if overdue by more than 14 days
            if(daysOverdue > 14){
                double fine = (daysOverdue - 14) * 10;
                order.setFine(fine);
                System.out.println("Days overdue: " + (daysOverdue - 14));
                System.out.println("Fine amount: " + fine);
            } else {
                System.out.println("No fine");
            }
        } else {
            System.out.println("Invalid position");
        }
    }
    
}
