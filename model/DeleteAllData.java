package model;

public class DeleteAllData implements IOOperation {
    @Override
    public void oper(Database db,User u) {
        db.deleteAllData();
    }
    
}
