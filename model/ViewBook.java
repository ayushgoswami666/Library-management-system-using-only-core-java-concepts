package model;
import java.util.*;

public class ViewBook implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        ArrayList<Book> books = db.getAllBooks();
        if(books.size() == 0){
            System.out.println("No books available");
            return;
        }
        for(int i = 0; i < books.size(); i++){
            System.out.println("Book " + (i+1));
            System.out.println(books.get(i));
            System.out.println("\n");
        }
    }
    
}
