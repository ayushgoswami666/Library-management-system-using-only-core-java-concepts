package model;
import java.util.Scanner;

public class Admin extends User {
     
    public Admin(String name){
        super(name);
        this.operation = new IOOperation[]{
              new ViewBook(),
              new Addbook(),
              new DeleteBook(),
              new Search(),
              new DeleteAllData(),
              new ViewOrder(),
              new Exit()
        };

    }
    public Admin(String name, String email, int phonenumber){
        super(name,email,phonenumber);
        this.operation = new IOOperation[]{
              new ViewBook(),
              new Addbook(),
              new DeleteBook(),
              new Search(),
              new DeleteAllData(),
              new ViewOrder(),
              new Exit()
        };


    }
    
    @Override
    public void menu(Database db, User u) {
        int n = 0;
        do{
            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. View Book");
            System.out.println("2. Add Book");
            System.out.println("3. Delete  Book");
            System.out.println("4. Search Book");
            System.out.println("5. Delete all data");
            System.out.println("6. View Orders ");
            System.out.println("7. Exit ");
            System.out.println("================================");
            System.out.print("Select option: ");
            Scanner sc = new Scanner(System.in);
            n = sc.nextInt();
            if(n >= 1 && n <= 7){
                this.operation[n-1].oper(db, u);
            } else {
                System.out.println("Invalid option");
            }
        }while(n != 7);
    }
    
}
