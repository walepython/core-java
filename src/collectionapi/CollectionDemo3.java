package collectionapi;


import java.util.*;

public class CollectionDemo3 {

    public static void main(String[] args) {

        // Collections is a class

        /*List<Integer> val = new ArrayList<>();
        val.add(67);
        val.add(29);
        val.add(24);
        val.add(26);

        Collections.sort(val);
        Collections.reverse(val);
        System.out.println(val);*/

       /* for(Integer i: val){
            System.out.println(i);
        }*/

        // set: this does not allow duplicate, and it gives its element randomly.

        //Set<Integer> set1 = new HashSet<>();

        /* Set<Integer> set1 = new TreeSet<>(); // this we sort by default

        set1.add(23);
        set1.add(23);
        set1.add(35);
        set1.add(14);
        set1.add(38);
        System.out.println(set1);*/


        // map: this is a key value pair type

        Map<String,Integer> my_map = new HashMap<>();

        my_map.put("david",78);
        my_map.put("Alex",67);
        my_map.put("Anderson",54);
        my_map.put("peace",78);

        // my_map.put("david", 89); // it does not allow duplicate key

       // System.out.println(my_map);
        //System.out.println(my_map.get("david"));

        System.out.println(my_map.keySet());

        String name = "alex";

        int v = name.length();

        Set<String> keys = my_map.keySet();

        for(String k: keys){
            System.out.println(k + " : " + my_map.get(k));
        }

        // Stack(lifo) -> last in first out

       /* Stack<Integer> val = new Stack<>();

        val.add(23);
        val.add(17);
        val.add(35);

        //System.out.println(val);

        //System.out.println(val.peek());

        val.push(48);
        System.out.println(val.peek());
        //System.out.println(val);
        val.pop();
        System.out.println(val);
        System.out.println(val.peek());
*/

       // Queue (fifo) -> first in first out

       /* Queue<Integer> val = new LinkedList<>();

        val.add(27);
        val.add(47);
        val.add(33);

        System.out.println(val);
        val.poll();
        System.out.println(val);
        System.out.println(val.peek());
        System.out.println(val);
        val.remove();
        System.out.println(val);
        val.remove(47);
        System.out.println(val);
*/
    }
}
