package collectionapi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class CollectionDemo1 {

    public static void main(String[] args) {

        // this can accept any type of object

       /* Collection val = new ArrayList();

        val.add(5);
        val.add(3.5);
        val.add("7");
        val.add(6.3f);
        val.add(new String("hello"));

        System.out.println(val);*/

        // this accept only integer object

    /*    Collection<Integer> val = new ArrayList<>();
        val.add(6);
        val.add(26);
        val.add(63);
        //System.out.println(val);

        Iterator<Integer> it = val.iterator();
        *//*System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.next());*//*

        *//*while (it.hasNext()){
            System.out.println(it.next());
        }*//*


        *//*for(Object obj:val){
            System.out.println(obj);
        }*//*


       *//* for(Integer obj:val){
            System.out.println(obj);
        }*/


        List<Integer> val = new ArrayList<>();

        val.add(6);
        val.add(26);
        val.add(63);
        val.add(1,38);

        for(int i =0;i<val.size();i++){
            System.out.println(val.get(i));
        }
        //System.out.println(val.get(2));
    }
}
