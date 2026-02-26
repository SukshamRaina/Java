
//WAP to implement operators in your program.Utilise all types as per your operation. Make a grading system
import java.util.Scanner;
public class grading_system {
    int rollno;
    String name;
    int marks=0;
    char grade;
    
    void accept(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Roll No");
        rollno=sc.nextInt();
        System.out.println("Enter Name");
        name=sc.nextLine();
        System.out.println("Enter Marks of 5 subjects");
        for (int i = 0; i < 5; i++) {
            marks+=sc.nextInt();
        }
        int per=(marks/500)*100;

        if (marks>=90) {
            grade='A';
        }
        else if (marks>=80 && marks<90) {
            grade='B';
        }
        else if (marks>=70 && marks<80) {
            grade='C';
        }
        else if (marks>=60 && marks<70) {
            grade='D';
        }
        else{
            grade='F';
        }

}
    void display(){
        System.out.println("Roll No "+rollno);
        System.out.println("Name "+name);
        System.out.println("Marks "+marks);
        System.out.println("Grade "+grade);
    }
    public static void main(String[] args) {
        grading_system obj = new grading_system();
        obj.accept();
        obj.display();
    }
}

