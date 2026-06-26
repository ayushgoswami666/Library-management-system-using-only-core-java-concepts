package model;
import java.util.*;

public class Search implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter book name to search");
        String searchName = sc.nextLine();
        
        ArrayList<Book> books = db.getAllBooks();
        boolean found = false;
        
        for(int i = 0; i < books.size(); i++){
            if(books.get(i).getName().equalsIgnoreCase(searchName)){
                System.out.println("Book found at position " + (i+1));
                System.out.println(books.get(i));
                found = true;
                break;
            }
        }
        
        if(!found){
            System.out.println("Book not found");
        }
    }
    
}
