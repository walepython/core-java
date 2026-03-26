package OOPpackage.objectdemopackage;



// OOP concept: encapsulation, inheritance, polymorphism and abstraction

class Student{
    String studentName;
    int studentAge;

    public Student() {
       this.studentName = "david";
       this.studentAge = 23;
    }

    public void studentInfo(){
        System.out.println("you are welcome "+ this.studentName + " you are "+ this.studentAge+ "years old");
    }

    public void info(){
        System.out.println("you are welcome "+studentName +"you are "+ studentAge+ "years old Again");

    }

    // static block: this is a block of code that we be executed immediately the class is being instantiated

    /*static {
        System.out.println("hello static block");
    }*/


}


public class ObjectOrientendDemo3 {

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student();

        Student s3 = new Student();


        s2.studentName = "paul";
        s2.studentAge = 26;

        s3.studentName = "patrick";
        s3.studentAge = 27;
        s1.studentInfo();
        //s2.studentInfo();

        s1.info();
        s2.info();

//         ObjectOrientedDemo4 obj = new ObjectOrientedDemo4();
//         ObjectOrientedDemo4 obj1 = new ObjectOrientedDemo4("john", 21 );
//         ObjectOrientedDemo4 obj2 = new ObjectOrientedDemo4("paul",25,200);
//         ObjectOrientedDemo4 obj3 = new ObjectOrientedDemo4("peter",27,300);
//
//         obj3.show1();
//         obj1.show();
    }
}
