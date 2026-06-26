package model;

public abstract class  User {
    // protected keyword to make it accssible at the package level and to the child class
    protected String name;
    protected String email;
    protected int phonenumber;
    protected IOOperation[] operation;
//  the three diffrent constructor are initialized because to deal with diffreent situations
// 1. default constructor which helps to create the object when the data will be provided by the user later
    public User(){}
// 2. this constructor will to create the object when only name is available
    public User(String name){
        this.name = name;
    }
// 3. this constructor will to create the object when name, email and phonenumber is available 
// the whole date is came from  the database
     public User(String name, String email, int phonenumber){
        this.name = name;
        this.email = email;
        this.phonenumber = phonenumber;
     }
    //  only getter method is used beacuse to restrict the user to read only the data and not to modify it
//      if the setter method is used then the user can modify the data which is not allowed in this case  
     public String getName(){
        return name;
     }
     public String getEmail(){
        return email;
     }
     public int getPhonenumber(){
        return phonenumber;
     }
     abstract public void menu(Database db ,User u);
    
}
