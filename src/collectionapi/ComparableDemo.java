package collectionapi;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee>{
    private String name;
    private int age;
    private String city;

    public Employee(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public void show(){
        System.out.println("my name is " + this.name + "I am "+ this.age + "And I am from "+this.city);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", city='" + city + '\'' +
                '}';
    }

    @Override
    public int compareTo(Employee e) {
        return (this.age<e.age)?-1:1;
    }
}
public class ComparableDemo {
    public static void main(String[] args) {

        Employee e1 = new Employee("paul",21,"London");
        Employee e2 = new Employee("john",34,"Newyork");
        Employee e3 = new Employee("Chris",18,"Lagos");
        Employee e4 = new Employee("banaba",24,"London");

        List<Employee> employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);

        Collections.sort(employees);

        for(Employee e: employees){
            System.out.println(e);
        }

        /*for(Employee e: employees){
            System.out.println("My name is "+ e.getName()+ "I am" + e.getAge()+ " And I came from "+e.getCity());
            e.show();
        }*/
    }
}
