/*
b) else if ladder
multiple conditions, multi level conditions
syntax:
if(condition){
statement;
}
else if(condition)
{
statement
}
.
.
else{
statement
}
Write a program to design a menu driven program that first prompt user for a choice and works accordingly.
1.To design a clean and easy to upload page, organizations ask to follow a lite
design for the first user interface(UI).
on running this application, our application Displays a Greeting Message from the company's name and a tag line.
2. display menu ask user to enter numbers between 1 to 5 and against
every number we have a service call that define the purpose and functioning of that service.
your task here to define and design the service in detail associated with the service number.
imagine yourself as developer , imagine a organization and services your r offering with a menu driven approach?*/
import java.util.Scanner;
class elseIfLadderExample{
    public elseIfLadderExample(){
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("            Welcome to NexoraTech Solutions");
        System.out.println("           Empowering Digital Excellence !!!");
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }
    void displayServices(){
        Scanner sc=new Scanner(System.in);
        System.out.println("******************* Services Provided by Us *******************");
        System.out.println("1.Website Development Service");
        System.out.println("2.Mobile Application Development");
        System.out.println("3.Cybersecurity & Data Protection");
        System.out.println("4.Cloud Storage & Backup Solutions");
        System.out.println("5.IT Training & Certification Programs");
        System.out.println("6.Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice==1){

        }
        else if (choice==2){}
        else if (choice==3){}
        else if (choice==4){}
        else if (choice==5){}
        else if (choice==6){}
        else {
            System.out.println("Invalid Option\nPlease Choose From Available Services");
        }


    }


    public static void main(String[] args){
        elseIfLadderExample obj=new elseIfLadderExample();
    }

}