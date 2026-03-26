package OOPpackage.inheritance;


// multilevel Inheritance

class Vehicle{

    public void vehicleMethod(){
        System.out.println("hello method1 in vehicle class");
    }
}

class Car extends Vehicle{
    public void carMethod(){
        System.out.println("hello car method in Car class");
    }
}

class Bus extends Car {
    public void busMethod() {
        System.out.println("hello bus method in Bus class");
    }
}

public class InheritanceDemo3 {


    public static void main(String[] args) {
        Vehicle obj = new Vehicle();
        obj.vehicleMethod();

        Car obj1 = new Car();
        obj1.carMethod();
        obj1.vehicleMethod();

        Bus obj2 = new Bus();
        obj2.busMethod();
        obj2.carMethod();
        obj2.vehicleMethod();

    }
}
