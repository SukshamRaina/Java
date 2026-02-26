/*
easy 1  control structure loops
easy 2  array
hard 1  oops
hard 2  method based overriding or overloading

Example Program:-this is a example of multifactor authentication system (MFA)
Accept Login Id, username, password, dept code(cs/it/marketing/acc)
first accept dept code from user and validate against the provided codes, if user failes
to enter valid dept code, don't ask for further credentials and end program with a good bye message.
if user enter a valid dept code, ask for Login Id (validate against 01,02,03),
if user enter correct login id, proceed for next level and ask for password other ends program here.
In this example, assume you have error codes for every authentication level and prompt user with
error code and reason on entering incorrect credentials.*/

import java.util.Scanner;

public class MFA{
    void validate(){
        String deptCode,loginId;
        int pass;
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your Department Code : ");
        deptCode=sc.nextLine();
        if (deptCode.equalsIgnoreCase("CS")||deptCode.equalsIgnoreCase("IT")||deptCode.equalsIgnoreCase("Marketing")||deptCode.equalsIgnoreCase("Acc")){
            System.out.print("Enter your Login ID : ");
            loginId=sc.nextLine();
            if (loginId.equals("User01")||loginId.equals("User02")||loginId.equals("User03")){
                System.out.print("Enter your Password : ");
                pass=sc.nextInt();
                sc.nextLine();
                if (pass==123){
                    System.out.print("Login Successful !!!");
                }
                else{
                    System.out.print("ERROR : Wrong Password !!!");
                }
            }
            else{
                System.out.print("ERROR : Incorrect User ID !!!");
                System.exit(0);
            }

        }
        else {
            System.out.print("Good bye");
            System.exit(0);
        }
        }
        public static void main(String[] args){
        MFA obj=new MFA();
        obj.validate();
        }

    }

