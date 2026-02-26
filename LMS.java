//Program to demonstrate working of inheritance concepts(how we apply single level & multi level inheritance on classes
import java.util.Scanner;
class Library_Management_System{
    int total_books=1000;
    String Code="Lib01";
    public void Display(){
        System.out.println("Welcome to online library management system");
        System.out.println("Total number of books:"+total_books);
        System.out.println("Library code for CSE Dept:"+Code);
    }
}
class User_info extends Library_Management_System{
    int reg;
    String Name;
    int no_of_books_issued=0;
    Scanner sc=new Scanner(System.in);
    void Accept(){
        System.out.println("Enter your registration number:");
        reg=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your name:");
        Name=sc.nextLine();
        System.out.println("Enter how many books issued for you by csc:");
        no_of_books_issued=sc.nextInt();
    }
    void displayUserinfo(){
        System.out.println("Login User Information is");System.out.println("Name is "+Name);
        System.out.println("Registration number is "+reg);
        System.out.println("Total books issued are "+no_of_books_issued);
        System.out.println("Remaining books "+ (total_books-no_of_books_issued));
    }
}
/*create a new class and store list of 10 books on the basis of user login issue books on priority
the first user login will get access to all books but can issue only 2 books at a time after this u can ask other user login and display remaining
books only
 */
class bookInfo extends User_info{
    String[] books={"a","b","c","d","e","f","g","h","i","j"};

    void bookDisplay(){
        super.Accept();
        int n=books.length;
        System.out.println("Available Books : \n");
        for (int i=0;i<n;i++) {
            System.out.printf("%s ",books[i]);
        }
        System.out.println();
        while (true){

        }
    }
}
class LMS{
    public static void main(String[] args){

        bookInfo obj=new bookInfo();
        obj.displayUserinfo();
        obj.bookDisplay();
    }
}