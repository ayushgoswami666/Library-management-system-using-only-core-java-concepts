package model;
import java.util.*;

public class Order {
    private String userName;
    private String bookName;
    private Date orderDate;
    private String status;
    private Date borrowDate;
    private Date returnDate;
    private double fine;
    
    public Order(){}
    
    public Order(String userName, String bookName, String status){
        this.userName = userName;
        this.bookName = bookName;
        this.status = status;
        this.orderDate = new Date();
        this.fine = 0;
    }
    
    public String toString(){
        String text = "User Name: " + userName + "\nBook Name: " + bookName + "\nOrder Date: " + orderDate + "\nStatus: " + status + "\nBorrow Date: " + borrowDate + "\nReturn Date: " + returnDate + "\nFine: " + fine;
        return text;
    }
    
    public String getUserName(){
        return userName;
    }
    
    public void setUserName(String userName){
        this.userName = userName;
    }
    
    public String getBookName(){
        return bookName;
    }
    
    public void setBookName(String bookName){
        this.bookName = bookName;
    }
    
    public Date getOrderDate(){
        return orderDate;
    }
    
    public void setOrderDate(Date orderDate){
        this.orderDate = orderDate;
    }
    
    public String getStatus(){
        return status;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
    public Date getBorrowDate(){
        return borrowDate;
    }
    
    public void setBorrowDate(Date borrowDate){
        this.borrowDate = borrowDate;
    }
    
    public Date getReturnDate(){
        return returnDate;
    }
    
    public void setReturnDate(Date returnDate){
        this.returnDate = returnDate;
    }
    
    public double getFine(){
        return fine;
    }
    
    public void setFine(double fine){
        this.fine = fine;
    }
}
