package model;
import java.util.*;
 public class Main {
        static Scanner s;
        static Database db;
    public  static void main(String[] args) {
        s = new Scanner(System.in);
        db = new Database();
        System.out.println("Welcome to the libraray management system");

        int num;
        do{
        System.out.println("0. Exit\n1. LOGIN \n2.New User");
         num = s.nextInt();
        switch(num){
            case 1: login();
                break;
            case 2: newUser();
                break;
            case 0: System.out.println("Thank you for using Library Management System");
                break;
            default: System.out.println("Invalid option");
        }}while(num != 0);
    }
    private static void login(){
        System.out.println("Enter your phone number");
        int phonenumber = s.nextInt();
        System.out.println("Enter your email");
        String email = s.next();
        int index = db.login(phonenumber,email);
        if(index != -1){
            User u = db.getUser(index);
            System.out.println("Login successful");
            System.out.println("Welcome " + u.getName());
            u.menu(db, u);
        } else {
            System.out.println("Login failed");
        }
    }
    private static void newUser(){
        System.out.println("Enter your name");
        String name = s.next();
        System.out.println("Enter your email");
        String email = s.next();
        System.out.println("Enter your phone number");
        int phonenumber = s.nextInt();
        System.out.println("1.Admin\n"+ "2.Normal User");
        User u;
        if(s.nextInt() == 1){
            u = new Admin(name,email,phonenumber);
            
        }
        else{
            u = new NormalUser(name,email,phonenumber);
            
        }
         db.Adduser(u);
        u.menu(db, u);
    }



    
    }
