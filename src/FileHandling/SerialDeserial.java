package FileHandling;


import java.io.*;

class Student implements Serializable{
    //private static final long serialVersionUID = 2L;

    private String name;
    private int age;
    private transient String gender; // if we don't want a paticular variable to be serialized we will use transient

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public Student() {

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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}
public class SerialDeserial {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        Student s1 = new Student("kings",23);
        //Student s2 = new Student();
        //s1.setName("David");
        //s1.setAge(21);
        //System.out.println(s1);
        //s1.setGender("Male");
        //System.out.println(s1.getGender());

        File file1 = new File("C:\\Users\\HP\\OneDrive\\Desktop\\javaFile\\file13.txt");
        FileOutputStream fos = new FileOutputStream(file1);
        ObjectOutputStream os = new ObjectOutputStream(fos);
        os.writeObject(s1); // for serialization
        System.out.println("the student oject has been serialized successfully");


        // how to deserialized

        /*FileInputStream fis = new FileInputStream(file1);
        ObjectInputStream os = new ObjectInputStream(fis);
        Student s2 = (Student) os.readObject();
        System.out.println(s2.getGender());
        System.out.println(s2.getName());
        System.out.println(s2);*/

    }
}
