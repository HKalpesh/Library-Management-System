import java.util.Scanner;
public class Main{
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main (String []args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter name");
        String name=sc.next();

        System.out.println("enter department");
        String department =sc.next();

        System.out.println("enter rollno ");
        int rollno=sc.nextInt();

        User user=new User(name,department,rollno);
        System.out.println("user created: "+user.getName());
        int choice=0;
        
        Library lib=new Library();
        while(choice != 6){
            System.out.println("1.add book \n 2. view book\n 3.search book\n 4.issue book\n 5.return book\n 6. exit");
            System.out.println("enter your choice");
            choice = sc.nextInt();
            switch(choice){
                case 1-> { 
                    System.out.println("enter book name");
                    String bookName=sc.next();
                    lib.addBook(bookName);

                }
                case 2-> {
                    lib.viewBook();

                }
                case 3-> { 
                    System.out.println("enter book name");
                    String bookName=sc.next();
                    try{
                    lib.searchBook(bookName);
                    }
                    catch(BookNotFound e){
                        System.out.println("error: "+e.getMessage());
                    }
                }
                
                case 4-> { 
                    System.out.println("enter book name");
                    try {
                        String bookName=sc.next();
                        System.out.println("enter issue date");
                        int date= sc.nextInt();
                        
                        lib.issueBook(bookName, date);
                        
                    } catch (AlreadyIssuedException| IssuedBookNotFound e) {
                        System.out.println("error: "+e.getMessage());
                    }

                }
                case 5-> {
                    System.out.println("enter book name");
                    String bookName=sc.next();
                    System.out.println("enter return date");
                    int returnDate=sc.nextInt();
                    lib.returnBook(bookName, returnDate);
                
                }
                case 6-> {
                    System.out.println("exit");
                    sc.close();
                    return;
                }
                 default -> {
                    System.out.println("Invalid choice! Please select between 1 and 6.");
                }
                
            }
        }
        sc.close();

    }
}