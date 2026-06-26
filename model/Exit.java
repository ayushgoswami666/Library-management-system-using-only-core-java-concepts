package model;

public class Exit implements IOOperation {

    @Override
    public void oper(Database db,User u) {
        System.out.println("Thank you for using Library Management System");
        System.exit(0);
    }
    
}
