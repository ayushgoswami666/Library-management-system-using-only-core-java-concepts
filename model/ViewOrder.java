package model;
import java.util.*;

public class ViewOrder implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        ArrayList<Order> orders = db.getAllOrders();
        if(orders.size() == 0){
            System.out.println("No orders available");
            return;
        }
        for(int i = 0; i < orders.size(); i++){
            System.out.println("Order " + (i+1));
            System.out.println(orders.get(i));
            System.out.println("\n");
        }
    }
    
}
