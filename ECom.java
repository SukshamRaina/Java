/* Wap to design e-commerce store application
 * design a class with name e-commerce store
 * when you run this it shows all available list of offline stores all over India
 * design a class with name user_login
 * its automatically promp user to enter its login details
 * design a class with name products
 * it shows all available products with name,code and price
 * design a function to select products from provided list with quantity
 * design a class with name cart
 * here you generate bill and apply discount on items selected by user*/
import java.util.Scanner;

class ECom{
    public ECom(){
        System.out.println("Welcome to E-Commerce Store Application !!!");
    }
    public static void main(){
        ECom obj = new ECom();

        Scanner sc = new Scanner(System.in);
        StoreData store=new StoreData();
        store.offlineStores();

        UserLogin ul=new UserLogin();
        ul.UserLogin();

        Products prod=new Products();
        prod.displayProducts();
        prod.shopping();

        Cart crt=new Cart(prod);
        crt.showTotal();
        crt.applyDiscount();



    }

}
class StoreData{
    void offlineStores(){
        System.out.println("Available offline Store are :");
        System.out.println("1. Jammu\n2. Delhi\n3. Chandigarh\n4. Bihar\n5. Chennai\n6. Kolkata");
}}
class UserLogin{
    Scanner sc = new Scanner(System.in);
    String username;
    int password;
    void UserLogin(){
        System.out.println("Enter Username");
        username=sc.nextLine().toLowerCase();
        System.out.println("Enter Password");
        password=sc.nextInt();
        sc.nextLine();

        if (username.equals("xyz")&& password==123){
            System.out.println("Login Successfully !!!");
        }
        else {
            System.out.println("Login Failed !!!");
            System.exit(0);
        }

    }
}
class Products{
    Scanner sc = new Scanner(System.in);
    int prodid,qty,price;
    double total=0.0;
    void displayProducts(){
        System.out.println("===Available Products ===");
        System.out.println("1. Laptop   50000");
        System.out.println("2. Phone    20000");
        System.out.println("3. Shoes    3000");
    }
    void shopping(){
        System.out.println("Enter Product id ");
        prodid=sc.nextInt();
        sc.nextLine();
        if (prodid==1){
            price=50000;
        }
        else if (prodid==2) {
            price=20000;
        }
        else if (prodid==3) {
            price=3000;
        }
        else{
            System.out.println("No Product Found !!!");
        }
        System.out.println("Enter Quantity ");
        qty=sc.nextInt();
        sc.nextLine();
        total=qty*price;


    }

}
class Cart{
    Products prod;
    Cart(Products prod) {
        this.prod = prod;
    }

    void showTotal(){
        System.out.println("Total Bill : "+prod.total);
    }
    void applyDiscount(){
        if (prod.total>30000){
            prod.total=prod.total-(0.1* prod.total);
            System.out.println("Total Bill After Discount: "+prod.total);
        }
    }
}

