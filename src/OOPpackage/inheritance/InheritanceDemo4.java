package OOPpackage.inheritance;


// hierarchical inheritance (parent class has more than one child class)

class Vehicle1 {
    public void vehicleMethod1() {
        System.out.println(" hello method1 in Vehicle1 class");
    }
}

class Car1 extends Vehicle1{
        public void car1Method(){
            System.out.println("hello car1 method in Car1 class");
        }
    }

class Bus1 extends Vehicle1 {
        public void bus1Method() {
            System.out.println("hello bus1 method in Bus1 class");
        }
    }


class Trailer extends Vehicle1 {
    public void trailerMethod() {
        System.out.println("hello trailer method in Trailer class");
    }
}
public class InheritanceDemo4 {
    public static void main(String[] args) {

        Car1 c = new Car1();
        Bus1 b = new Bus1();
        Trailer t = new Trailer();
    }
}

// hybride inheritance ( combination of singlelevel,multilevel and hirarchical inheritance)

class Father {
    public void fatherMethod() {
        System.out.println(" this is my House");
    }
}
class Firstchild extends Father{

    public void firstchildMethod(){
        System.out.println(" I am the first child");
    }

}
class Secondchild extends Firstchild{

    public void secondchildMethod(){
        System.out.println(" I am the second child");
    }

}

class Lastchild extends Father{

    public void lastchildMethod(){
        System.out.println(" I am the last chid ");
    }

}

