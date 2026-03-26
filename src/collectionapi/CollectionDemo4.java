package collectionapi;



import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class CollectionDemo4 {
    // define some method that we accept list of different type as an argument.
    // define some method that we return list of different type.

    public static List<String> langs(){
        List<String> stack = Arrays.asList("java","python","kotlin");

        return stack;
    }

    public static void fruits(List<String> str){
        for(String val:str){
            System.out.println(val);
        }
    }

    public static List<String> myFruits(List<String> str){
        return str;
    }

    public static List<Candidate> students(){
        List<Candidate> all_student = Arrays.asList(new Candidate("john" ,23 ,72),
                                                new Candidate("john" ,23 ,72),
                                                new Candidate("john" ,23 ,72));
        return all_student;
    }

    public static void main(String[] args) {

        System.out.println(langs());
        List<String> all_fruit =Arrays.asList("Apple", "Orange", "Banana");
        fruits(all_fruit);
        System.out.println(students());
        System.out.println(myFruits(all_fruit));
    }
}
