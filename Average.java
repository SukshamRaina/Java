import java.util.Scanner;

class Program1
{
    int n1,n2,n3,n4,n5;
    float avg;
    boolean Result;
    public void accept()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st Number");
        n1 = sc.nextInt();
        System.out.println("Enter 2nd Number");
        n2 = sc.nextInt();
        System.out.println("Enter 3rd Number");
        n3 = sc.nextInt();
        System.out.println("Enter 4th Number");
        n4 = sc.nextInt();
        System.out.println("Enter 5th Number");
        n5 = sc.nextInt();
    }
    public void Display()
    {
        avg=(n1+n2+n3+n4+n5)/5;
        System.out.println("Average "+avg);
        if (avg>=50) {
            System.out.print("True");
            }
        else{
            System.out.print("False");
        }
    }

}
public class Average {
    public static void main(String[] args) {
        Program1 obj = new Program1();
        obj.accept();
        obj.Display();
    }
}
