package model;
import java.util.Scanner;

public class NormalUser extends User {
    public NormalUser(String name){
        super(name);
        this.operation = new IOOperation[]{
              new ViewBook(),
              new Search(),
              new PlaceOrder(),
              new BorrowBook(),
              new CalculateFine(),
              new ReturnBook(),
              new Exit()
        };
    }
    public NormalUser(String name, String email, int phonenumber){
        super(name,email,phonenumber);
        this.operation = new IOOperation[]{
              new ViewBook(),
              new Search(),
              new PlaceOrder(),
              new BorrowBook(),
              new CalculateFine(),
              new ReturnBook(),
              new Exit()
        };
    }
    @Override
    public void menu(Database db, User u) {
        int n = 0;
        do{
            System.out.println("\n========== USER MENU ==========");
            System.out.println("1. View Book");
            System.out.println("2. Search Book");
            System.out.println("3. Place Order");
            System.out.println("4. Borrow Book");
            System.out.println("5. Calculate Fine");
            System.out.println("6. Return Book ");
            System.out.println("7. Exit ");
            System.out.println("================================");
            System.out.print("Select option: ");
            Scanner sc = new Scanner(System.in);
            n = sc.nextInt();
            if(n >= 1 && n <= 7){
                this.operation[n-1].oper(db,u);
            } else {
                System.out.println("Invalid option");
            }
        }while(n != 7);
    }
    
}
