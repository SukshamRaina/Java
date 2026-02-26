/*
Function/Method /Subroutines/Procedures
Group of statements combine to perform specific tasks
    Benefit of methods in java
    1. Modular Approach
    2. Easy to understand
    3. Easy to update or modify
    4. Easy to find errors
    5. Reusability


    Methods








    Syntax
    1.Method Declaration        //defining
    syntax
    return type method Name (Parameter List );
    2. Method Definition
    Syntax
    return type Method Type (Parameter List)  // working
     {
     statements
     }
     Note:-Declaration  and definition match
     3. Method Calling (call by value and call by reference)
     syntax
     Method Name(argument list);


     Return type parameter relevance :-usage and its working in terms of software development
     1. when no method is dependent on a method it has to work independently
     we declare that method with no return type and parameter
     2. when we have to pass a value (k/a argument ) on calling of a method means that method must be declared with parameters .
     3. when a method is dependent on the execution of the method means the dependant method must be declared with parameters
     and on which it is dependent must be declared with the return .

     */
import java.util.Scanner;
class ATM{

    void Welcome_Message(){
        System.out.println("Welcome to ABC bank ");
    }
    Boolean Validate()
    { int Pin;
        System.out.println("Enter Your pin ");
        Scanner sc =new Scanner(System.in);
        Pin = sc.nextInt();
        if(Pin == 123)

        {
            return true;
        }
        else
        {
            return false;
        }
    }

void Display_Bal(float bal )
{
    System.out.println("Your Balance is "+bal);
}
public static void main(String args[]){
    ATM obj =new ATM();
    Boolean res;
    obj.Welcome_Message();
    res = obj.Validate();
    if(res == true )
    {
        System.out.println("Successfully Login ");
        obj.Display_Bal(10000f);
    }
    else
    {System.out.println("Login Failed");
    }
}
void withdraw(int amount ){
    int bal = 10000;
    if (amount >bal){
        System.out.println("Not sufficient balance");
    }
    else
        System.out.println("Remaining Balance :"+(bal-amount));
}}