package ExcersisPackage;

import java.util.Scanner;

// Question 1C

// Polymorphism in Java

//Polymorphism means “many forms.” In Java, it allows one object to behave in different ways depending on the context.
//In simple terms:
//👉 The same method name can do different things.


class Animal{
    public void sound (){
        System.out.println("animal make a sound");

    }
}
class Dog extends Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    public void sound() {
        System.out.println("Cat meows");
    }
}
// Question 2B
class Cal {
    public int calculate(int x,int y){
        int num = x + y;
        return num;
    }
}
// Question 2C
//A superclass (parent) is a general class.
// A subclass (child) inherits from the superclass using extends.

class Vehicle {  // Superclass
    void move() {
        System.out.println("Vehicle moves");
    }
}

class Car extends Vehicle {  // Subclass
    void wheels() {
        System.out.println("Car has 4 wheels");
    }
}


// Question 3B

class Grade{
    public void grade(){
        Scanner cs = new Scanner(System.in);
        System.out.print("Enter score: ");
        int x = cs.nextInt();
        if(x>=70){
            System.out.println("A");
        }
        else if (x<70 && x >60) {
            System.out.println("B");
        }
        else if (x<60 && x >50) {
            System.out.println("C");
        }
        else if (x<50 && x >40) {
            System.out.println("D");
        }
        else{
            System.out.println("F");
        }
    }
}

// Question 4A

/*
    (a) Six Principles of Good Programming
    Modularity – Divide into modules.

    Clarity – Code should be readable.

    Simplicity – Avoid complexity.

    Efficiency – Optimize time and memory.

    Reusability – Use inheritance, composition.

    Maintainability – Easy to update/fix.
*/

// Question 4B

/*
    (b) Two Broad Categories of Data Types in Java
    Primitive Types – Built-in: byte, short, int, long, float, double, char, boolean.

    Reference Types – Objects, arrays, strings, classes, interfaces.
*/

// Question 4C

 class DisplayInfo {
    public void dispaly() {
        String name = "John Doe";
        int age = 25;
        double height = 5.9;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " ft");
    }
}


//QUESTION 5A

//(a) Inheritance in Java with Example
//Inheritance allows a class to acquire properties and methods of another class.

// and we have 5 type of Inheritance which is ( singleLevel,multilevel,multiple,hierarchical,hibred)

//Example of singlelevel
// is when one subclass inherit from superclass
/*class Animal{
    public void sound (){
        System.out.println("animal make a sound");

    }
}
class Dog extends Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}*/

//Example of multilevel
//is when one subclass inherit from superclass
// and another subclass inherit from the subclass that inherit from superclass

/*class Animal{
    public void sound (){
        System.out.println("animal make a sound");

    }
}
class Dog extends Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}
class Pet extends Dog {
    public void sound() {
        System.out.println("pet can be animal");
    }
}*/

// Question 5B

/*
    (b) Primitive Data Types
    Primitive types are the most basic data types in Java.

    List: byte, short, int, long, float, double, char, boolean.

    Four explained:

    int – 32-bit integer.

    double – 64-bit floating point.

    char – 16-bit Unicode character.

    boolean – true or false.
*/

// Question 5C

/*
    (c) Three Conditional Statements
    if statement – Executes block if condition true.

    if-else – One block if true, another if false.

    switch – Selects among multiple cases.

    Example:

    java
    if (x > 0) { ... }
    if (x > 0) { ... } else { ... }
    switch (day) { case 1: ... break; }

*/


// QUESTION 6A
// (a) Operators in Java
// Operators are symbols that perform operations on variables and values.

// QUESTION 6B
// (b) Two Types of Operators with Examples
//Arithmetic Operators – +, -, *, /, %
// Example
//int sum = 10 + 5; // 15

//Relational Operators – ==, !=, >, <, >=, <=

// Example
//boolean isEqual = (5 == 3); // false

// QUESTION 6C

//int a = 10;
//        a += 5;  // a = 15
//        a -= 3;  // a = 12
//        a *= 2;  // a = 24
//        a /= 4;  // a = 6
//        a %= 2;  // a = 0
//        System.out.println("Final a: " + a);

public class ClassTest {
    public static void main(String[] args) {
        /*int[] numbers = {10, 25, 8, 17, 42};
        int check = 17;
        boolean found = false;

        for (int num : numbers) {
            if (num == check) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(check + " is in the array.");
        } else {
            System.out.println(check + " is not in the array.");
        }*/
       /*Dog dog = new Dog();
       dog.sound();
       Cal c = new Cal();
       System.out.println(c.calculate(32,20));*/
        Grade g = new Grade();
        g.grade();


    }
}
