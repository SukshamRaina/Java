/*
* OOPS Concepts
* 1. Encapsulation
* 2. Abstraction
* 3. Inheritance
* 4. Polymorphism

*Normal Class
* Blueprint
* concrete function(normal function with definition)
* member variables(stores data)

* Abstraction Class(can't be instantiated)
* Abstract Function (function without definition)
* Concrete Function

* Polymorphism
* Poly:many     ||morph:forms
* ability to exist in many form
* Types:
* 1. Function Overloading/ Static Polymorphism  /Early Binding
* 2. Function Overriding/  Dynamic Polymorphism /Late Binding / Compile time polymorphism
* */
//import java.io.*;
//import java.util.Scanner;
//class OOPS{
//    void Welcome(){
//        System.out.println("Welcome Student Management System");
//    }
//    void Welcome(String name){
//        System.out.println("Welcome "+name);
//    }
//
//    void Welcome(String name,String Rollno){
//        System.out.println("Welcome "+name+" Roll no "+Rollno);
//    }
//
//    public static void main() {
//        OOPS obj = new OOPS();
//        obj.Welcome();
//        obj.Welcome("Suksham");
//        obj.Welcome("Suksham","2024a6r028");
//    }
//}
/*Number of parameter || type of parameter || order of parameter */
//Process of linking with process calling is k/as function binding
/*
Function Overriding :- Polymorphism
Existing class ke function definition ko runtime pe new class ke function definition update krenge.

Inheritance
 */
//import java.io.*;
//import java.util.Scanner;
//class ProgramX{
//    void fun1(){
//        System.out.println("Old Definition");
//    }
//}
//class ProgramY extends ProgramX
//{
//    void fun1(){
//        System.out.println("New Definition");
//    }
//
//}
//class OOPS{
//
//    public static void main() {
////        ProgramX obj = new ProgramX();
////        obj.fun1();
//        ProgramY obj = new ProgramY();
//        obj.fun1();
//
//    }
//}
/*
    Constructor in java
    1.Special type of method with same name as class name
    2.always declared as public.
    3.no return type not even void
    4. use to initialize member variables
    5.no need to call, automatically get called when we create instance(object of a class)
    6.Types of Constructor:
       Default Constructor/ Constructor with default value / parametrized constructor/
       Constructor overloading
    7. In inheritance,the hierarchy of Constructor is first base class Constructor will get
       invoked and then child class Constructor even though we always crate child class object in inheritance


 */
////Program to implement constructor overloading
//class StudentManagementSystem{
//    public StudentManagementSystem(){                //default constructor or constructor without parameter
//        System.out.println("Welcome to Student Management System");
//        /*Code to establish connection with database*/
//    }
//    public StudentManagementSystem(String name){                //parameterized constructor or constructor with parameter
//        System.out.println("Welcome to Student Management System "+name);
//        /*Code to establish connection with database*/
//    }
//}
//class Test3{
//    public static void main(){
//        StudentManagementSystem obj= new StudentManagementSystem();
//        StudentManagementSystem obj1= new StudentManagementSystem("ABC");
//    }
//}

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