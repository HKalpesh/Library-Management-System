
import java.util.ArrayList;
import java.util.HashMap;

class BookNotFound extends Exception{
    public BookNotFound(String message) {
        super(message);
    } 
}

class IssuedBookNotFound extends Exception{
    public IssuedBookNotFound(String message) {
        super(message);
    } 
}
class AlreadyIssuedException extends Exception{
    public AlreadyIssuedException(String message){
        super(message);
    }
}
class Library{
    private final ArrayList<String> availableBook=new ArrayList<>();
    private final HashMap<String , Integer> issuedBook=new HashMap<>();

    public void addBook(String bookName){
        availableBook.add(bookName);
        System.out.println("added book :"+bookName);
    }

    public void viewBook(){
        if(availableBook.isEmpty()==true){
            System.out.println("no book available");
        }
        else{
            System.out.println("book list :"+availableBook);
        }
    }

    public void searchBook(String bookName)throws BookNotFound{
        if(availableBook.contains(bookName)){
            System.out.println("available book: "+bookName);
        }
        else{
            throw new BookNotFound("book not found: "+bookName);
        }
    }
    
    public void issueBook(String bookName, int borrowdate) throws IssuedBookNotFound, AlreadyIssuedException{
        if (issuedBook.containsKey(bookName)) {
            throw new AlreadyIssuedException("book already issued: " + bookName);
        }
        if(availableBook.contains(bookName)==true){
            availableBook.remove(bookName);
            issuedBook.put(bookName,borrowdate);
        }
        else{
            throw new IssuedBookNotFound("issue book not available: ");

        }
        
    }
    public void returnBook(String bookName, int returnDate){
        if(issuedBook.containsKey(bookName)){
            int borrowDate = issuedBook.get(bookName);
            int daysBorrowed = returnDate - borrowDate;
            if(daysBorrowed>7){
                int fine=(daysBorrowed-7)*10;
                System.out.println("fine is :"+fine);
            }
            issuedBook.remove(bookName);
            availableBook.add(bookName);
        }
        else{
            System.out.println("return book not found");
        }
    }

}