
// Note : in java semi colon is used to end or terminate the statement 

// public , private ,protected ,default  -->  these are access specifiers 

// Access specifiers defines the scope 

// void is No return type and empty, not even zero   

// Main is the first executable statement of our program or entry pointṇ

// Static methods are those methods who get their memory before the class

// Syntax -  classname  ObjecName = New classname

// Execution flow of this program
// complier will start the program from line number 10 , then after reaching line number 11 it will read it 
// and then will go to the line number two and then it will return to line number 12 and then it will come to
// line number 4 then 5 and then will check the import statement and 6 then 7 and 8 then 13 and 14 and then will end the program 
//Function binding - Linkiing function calling with function defination 

/*
Java  program to assign values to variable
Variables are strorage locations .
whose values may or may not vary .
we can store  values in variable using 
1. Direct Method (Using assignment operator) 
and  2. Accept Method (Using Scanner class and convert method ) */

/*a= 1
b =1 
c=1 in python all the variables indicate the same block of memory ie 1 .
But in java 
it depend n reference or in which ascept the variable is taken .
*/


//Variable Declaration 
//Syntax: datztype variable name;

// Variable Initilization - value assign kar rahe hain to variable or jo reserve memory block rakha tha usko assign kar 
// rahe hain .

// Value assign to variables .

// Variable Life cycle 


// constructor - when the object is formed in the class 



// 1. Direct Method :
/*class Program{
    public  int a ;  //variable declaration 
    public void Display()
    {
       a = 5 ; // Variable Initilization usong direct method                  
       System.out.println("Value of a is "+ a);
    }
} 
class Main_P { 
    public static void main (String args[]){
        Program obj = new Program ();
        obj.Display();
    }
}*/
class Main_P{
    public int Rollno=1;
    String Name="ABC";
    char Grade='A';
    float marks=450f;
    double Per=90.5;
    public void Display(){
        System.out.println("Student Information is \nRollno is "+Rollno);
        System.out.println("Name "+Name);
        System.out.println("Grade "+Grade);
        System.out.println("Marks "+marks);
        System.out.println("Percentage ="+Per);
    }
        public static void main(String args[]){
        Main_P obj=new Main_P();
        obj.Display();
        }

    
}