import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
    
         while (true) {

            System.out.println("\n ========Library menu=========");
            System.out.println("1. Add Book");
            System.out.println("2. View Book");
            System.out.println("3. Add user");
            System.out.println("4. view users");
            System.out.println("5. issue Book");
            System.out.println("6. return Book");
            System.out.println("7. exit");
            System.out.println("Enter choice");

             int choice = sc.nextInt();
             switch (choice) {
                case 1:System.out.println("Enter book id:");
                int bookID = sc.nextInt();  
                sc.nextLine();

                System.out.println("Enter book title:");
                String title = sc.nextLine();
                library.addBook(new Book(bookID,title));

                break;

                case 3:System.out.println("Enter user ID:");
                int userId = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter User name");
                String name  = sc.nextLine();
                library.addUser(new User(userId,name));
                break;

                case 2:library.viewBooks();
                break;

                case 4:library.viewUsers();
                break;

                case 5: System.out.println("Enter book id to isue");
                library.issueBook(sc.nextInt());
                break;

                case 6:System.out.println("Enter book id to return");
                library.returnBook(sc.nextInt());
                break;

                case 7:System.out.println("Existing...");
                return;

                default:
                System.out.println("Invalid choice");
             }


            
         }    
    }
    
}
