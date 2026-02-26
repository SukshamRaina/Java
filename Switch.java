/*program: write a program to demonstrate working of switch, design a app for tax rebate calculation user will
enter total income, you will prompt user to enter the choice for tax rebate and amount utilize in that section
and you will calculate eligible amount for the tax rebate
donation ( max eligible amount 100000) and rebate is 2"%
insurance ( max eligible amount 50000) and rebate is 2.5 %
education ( max eligible amount 150000) and rebate is 3%
loan ( max eligible amount 120000) and rebate is 3%*/
import java.util.Scanner;
public class Switch {
    public Switch(){
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("            Welcome To Tax Rebate Calculator");
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }

    void accept(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your Total Salary");
        int salary=sc.nextInt();
        sc.nextLine();
        System.out.println("Tax rebate Categories");
        System.out.println("1. Donation");
        System.out.println("2. Insurance");
        System.out.println("3. Education");
        System.out.println("4. Loan");
        System.out.println("5. Exit");
    }
    public static void main(String[] args){
        Switch obj=new Switch();

    }


}
