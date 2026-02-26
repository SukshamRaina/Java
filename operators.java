// Operators:

// 1.Arithmatic
// 2.Assignment
// 3.Arithmatic Assignment
// 4.Logical
// 5.Relational
// 6.Unary :- implemented using single operand categorized into two types
//     a.Increment ++ (increase value by 1) :-  further divided into 
//         i. pre increment or prefix      (value is increased before it is used in the expression)
//         ii. post increment or post fix  (value is used in the expression before it is increased)
//     b.Decrement -- (decrease value by 1) :- further divided into 
//         i.pre decrement or prefix       (value is decreased before it is used in the expression)
//         ii. post decrement or post fix  (value is used in the expression before it is decreased)
class operators{
    int a,b;
    void accept(){
        a=5;
        b=++a;
    }
    void display(){
        System.out.println("Value of a is "+a);
        System.out.println("Value of b is "+b);
    }
    public static void main(String[] args) {
        operators obj = new operators();
        obj.accept();
        obj.display();
    }
}