package model;
import java.util.*;

public class DeleteBook implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = db.getAllBooks();
        
        if(books.size() == 0){
            System.out.println("No books available to delete");
            return;
        }
        
        System.out.println("Enter book position to delete");
        int pos = sc.nextInt();
        
        if(pos > 0 && pos <= books.size()){
            db.deleteBook(pos-1);
        } else {
            System.out.println("Invalid position");
        }
    }
    
}
