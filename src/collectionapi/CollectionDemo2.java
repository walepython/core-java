package collectionapi;

import modifierpackage.modifierpack2.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Candidate{

    String name;
    int age;
    int mark;


    public Candidate() {
    }

    public Candidate(String name, int age, int mark) {
        this.name = name;
        this.age = age;
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Candidate{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", mark=" + mark +
                '}';
    }
}
public class CollectionDemo2 {

    public static void main(String[] args) {

        List<String> friuts = new ArrayList<>();
        friuts.add("apple");
        friuts.add("banana");
        friuts.add("orange");

       /* List<String> friuts = Arrays.asList("apple","banana","orange");

        System.out.println(friuts);

        for(String f: friuts){
            System.out.println(f);
        }*/

       /* Candidate s1 = new Candidate("john",23,72);
        Candidate s2 = new Candidate("wale",28,69);
        Candidate s3 = new Candidate("alex",31,82);

        List<Candidate> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);*/

        //System.out.println(students);

       /* List<Candidate> students = Arrays.asList(s1,s2,s3);
        System.out.println(students);*/

        List<Candidate> students =new ArrayList<>();

        students.add(new Candidate("john",23,72));
        students.add(new Candidate("blessing",18,57));
        students.add(new Candidate("alexander",37,60));
        students.add(new Candidate("lovet",25,82));
    }
}
