/* Sample Program to accept different data types values at runtime using scanner class and next() method*/
import java.util.Scanner;
class Program
{
    int n;
    String Name;
    char Grade;
    float Marks;
    double per;
    boolean Result;
    public void accept()
    {
        Scanner sc = new Scanner(System.in);     //step 2
        System.out.println("Enter Number");
        n = sc.nextInt();
        System.out.println("Enter Name");
        Name=sc.next();
        System.out.println("Enter Grade");
        Grade=sc.next().charAt(0);
        System.out.println("Enter Marks");
        Marks=sc.nextFloat();
        System.out.println("Enter Percentage");
        per=sc.nextDouble();
        System.out.println("Enter Result");
        Result=sc.nextBoolean();
    }
    public void Display()
    {
        System.out.println("Value of n is "+n);
        System.out.println("Value of Name is "+Name);
        System.out.println("Value of Grade is "+Grade);
        System.out.println("Value of Marks is "+Marks);
        System.out.println("Value of Percentage is "+per);
        System.out.println("Value of Result is "+Result);
    }

}
public class User_input
{
    public static void main(String args[])
    {
        Program obj = new Program();
        obj.accept();
        obj.Display();
    }
}