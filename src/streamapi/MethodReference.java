package streamapi;

import java.util.*;
import java.util.stream.Collectors;


public class MethodReference {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("peace","james","peter","samuel");

        //names.forEach(n-> System.out.println(n));

        // names.forEach(System.out::println);

       /* List<Student> students = Arrays.asList(
                new Student("alex"),
                new Student("jamesbond"),
                new Student("patrick")
        );
        students.forEach(b-> System.out.println(b));
        students.forEach(System.out::println);*/

        /*List<Student> students = names.stream()
                .map(name -> new Student(name))
                .collect(Collectors.toList());

        students.forEach(s-> System.out.println(s));*/

        List<Student> students = names.stream()
                .map(Student::new)
                .collect(Collectors.toList());
        students.forEach(System.out::println);
    }
}
