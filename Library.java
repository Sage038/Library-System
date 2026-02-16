import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    //add book
    public void addBook(Book book){
        books.add(book);
        System.out.println("Bookk added successfully");
    }

    //add user
    public void addUser(User user){
        users.add(user);
        System.out.println("User added succefully");
    }
    
    //view books
    public void viewBooks(){
        for(Book b : books){
            b.displayBook();
        }
    }

    //view users
    public void viewUsers(){
        for(User u : users){
            u.displayUser();
        }
    }

    //issue book
    public void issueBook(int bookID){
        for(Book b : books){
            if(b.id == bookID && !b.isIssued){
                b.isIssued = true;
                System.out.println("Book issued");
                return;
            }
        }
        System.out.println("Book not available");
    }

    //retutn book
    public void returnBook(int bookID){
        for (Book b : books){
            if(b.id == bookID && b.isIssued){
                b.isIssued = false;
                System.out.println("Book returned");
                 return;
            }
           
        }
        System.out.println("Invalid book ID");
    }
    
}
