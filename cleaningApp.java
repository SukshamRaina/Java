/*
Design and Implement Online Cleaning Service App
1.write analysis as per your understanding what are different classes, functions and services require to design this app
2.design a base class with func. to greet user on running this app
3.desin a func that ask user to login with email id and mobile number
4.design func. to display information entered by user and provide temporary id i.e. User1
5.design a class that hold all services details provided by app
6.Design multiple classes that inherits existing class service and implement latest updates of services(using func over ridding)
7.design class separately to display information about company,and specification on why user select this company,provide information about existing users,Google Ratings etc
 */
import java.util.Scanner;
class cleaningApp {
    void greetUser(){
        System.out.println("<<<<<<<<<<<<<<<<<Welcome To Clean-Hub !!!>>>>>>>>>>>>>>>>>");
    }
    public static void main(String[] args){
        cleaningApp obj1=new cleaningApp();
        obj1.greetUser();
        login lg=new login();
        lg.displayUserInfo();
        service sv=new service();
        sv.bookService();

    }


}
class login{
    Scanner sc=new Scanner(System.in);
    String email,mobile,tempId;
    static int counter=0;
    public login(){
        System.out.print("Enter your email id: ");
        email=sc.nextLine();
        System.out.print("Enter your Mobile number: ");
        mobile=sc.nextLine();
        counter++;
        tempId = "User" + counter;
    }
    void displayUserInfo() {
        System.out.println("==== User Information ====");
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        System.out.println("Temp ID: " + tempId);
    }

}
class service{
    int choice;
    Scanner sc=new Scanner(System.in);
    void showServiceDetails(){
        System.out.println("======= Service Provided By Us !!! =====");
        System.out.println(" Service ");
        System.out.println("1. Home Cleaning\n2. Vehicle Cleaning\n3. Roof Cleaning \n4. Water Tank Cleaning");
    }
    void bookService(){
        do {
            showServiceDetails();
            System.out.println("Enter your choice (0 to Exit): ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    HomeCleaning h = new HomeCleaning();
                    h.showServiceDetails();
                }

                case 2 -> {
                    VehicleCleaning v = new VehicleCleaning();
                    v.showServiceDetails();
                }

                case 3 -> {
                    RoofCleaning r = new RoofCleaning();
                    r.showServiceDetails();
                }

                case 4 -> {
                    WaterTankCleaning w = new WaterTankCleaning();
                    w.showServiceDetails();
                }

                case 0 -> {
                    System.out.println("Exiting Service Menu...");
                    Bill.generateBill();
                }

                default -> System.out.println("Invalid Choice!");
            }

        } while(choice != 0);
    }


}
class HomeCleaning extends service{
    void showServiceDetails(){
        int price=1500;
        System.out.println("Home Cleaning Service Selected");
        System.out.println("Includes dusting, mopping, bathroom cleaning.");
        System.out.println("Home Cleaning - ₹1500");
        Bill.addAmount(price);
        System.out.println("Service Booked Successfully \n");

    }
}

class VehicleCleaning extends service{
    void showServiceDetails() {
        int price=500;
        System.out.println("Vehicle Cleaning Service Selected");
        System.out.println("Includes exterior wash, interior vacuum cleaning.");
        System.out.println("Vehicle Cleaning - ₹500");
        Bill.addAmount(price);
        System.out.println("Service Booked Successfully \n");


    }
}
class RoofCleaning extends service{
    void showServiceDetails() {
        int price=2000;
        System.out.println("Roof Cleaning Service Selected");
        System.out.println("Includes moss removal and pressure washing.");
        System.out.println("Roof Cleaning - ₹2000");
        Bill.addAmount(price);
        System.out.println("Service Booked Successfully \n");

    }}

class WaterTankCleaning extends service{
    void showServiceDetails() {
        int price=1500;
        System.out.println("Water Tank Cleaning Selected");
        System.out.println("Includes sludge removal and full sanitization.");
        System.out.println("WaterTank Cleaning - ₹1500");
        Bill.addAmount(price);
        System.out.println("Service Booked Successfully \n");

    }
}
class Bill{
    static int totalAmount = 0;

    static void addAmount(int amount) {
        totalAmount += amount;
    }

    static void generateBill() {
        System.out.println("\n=========== FINAL BILL ===========");
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("Thank You for choosing Clean-Hub!");
    }
}

