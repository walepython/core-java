package OOPpackage.objectdemopackage;


class School{

    String name;
    String location;

    public School(String name, String location){
        this.name = name;
        this.location = location;
    }

    public String schoolInfo(){
        return  (" my school name is "+ this.name +" and its location is "+ this.location);

    }
}

class Candidate{
    String name;
    int age;
    School mySchool;

    public Candidate( String name, int age, School mySchool){
        this.name = name;
        this.age = age;
        this.mySchool = mySchool;
    }

    public void candidateInfo(){
        System.out.println("my nane is "+ this.name+ " I am" + this.age +this.mySchool.schoolInfo());
    }
}

public class ObjectOrientedDemo5 {
    public static void main(String[] args) {


        School school1 = new School("unilag","lagos");

        //System.out.println(school1.schoolInfo());

        School school2 = new School("Oxford","lagos");

        Candidate candidate1 = new Candidate("David",21,school2);

        candidate1.candidateInfo();
    }
}
