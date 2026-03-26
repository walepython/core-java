package FileHandling;

import java.io.*;

class Candidate implements Externalizable{ // we use this externalizable interface to ignore the variable
    //we don't want to serialize if we don't want to use the word transient for the variable

    private static final  Long serialVersionUID = 2L;
    private String name;
    private int age;
    private String gender;

    public Candidate(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public Candidate() {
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
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(age);
        out.writeObject(name);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
       age = in.readInt();
       name = (String) in.readObject();

    }
}

public class Externalisation {

    public static void main(String[] args) throws Exception {

        Candidate c1 = new Candidate();
        c1.setName("David");
        c1.setAge(31);
        c1.setGender("Male");
        //System.out.println(c1.getGender());

        File file1 = new File("C:\\Users\\HP\\OneDrive\\Desktop\\javaFile\\file12.txt");
        /*FileOutputStream fos = new FileOutputStream(file1);
        ObjectOutputStream os = new ObjectOutputStream(fos);
        os.writeObject(c1);
        System.out.println("the student oject has been serialized successfully");*/

        FileInputStream fos = new FileInputStream(file1);
        ObjectInputStream os = new ObjectInputStream(fos);
        Candidate c2 = (Candidate) os.readObject();
        System.out.println(c2.getAge());
        System.out.println(c2.getName());
        System.out.println(c2.getGender());


    }
}
