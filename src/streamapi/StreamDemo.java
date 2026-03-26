package streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class StreamDemo {

    public static void main(String[] args) {

       // List<Integer> list1 = Arrays.asList(12,4,13,8,3,7);

        /*for(int i = 0; i<list1.size();i++){

            System.out.println(list1.get(i));
        }*/

        /*for(Integer c: list1){
            System.out.println(c);
        }*/

        /*Consumer<Integer> con = new Consumer<Integer>() {
            @Override
            public void accept(Integer i) {
                System.out.println(i);
            }
        };
        list1.forEach(con);*/

        // OR

        /*Consumer<Integer> con = i-> System.out.println(i);
        list1.forEach(con);*/


        //list1.forEach(k-> System.out.println(k));


        List<Integer> list1 = Arrays.asList(11,4,13,8,3,7,2);
        //List<String> list2 = Arrays.asList("apple","banana","orange","pawpaw","grape","date");

        /*int sum = 0;
        for(Integer num : list1){
            if(num%2 == 0){
                num*=num;// num = 4
                sum+=num; // 24 +4
            }
        }
        System.out.println(sum);*/

       /* Stream<Integer> s1 = list1.stream();
        Stream<Integer> s2 = s1.filter(n->n%2==0);// [4,8,2]
        Stream<Integer> s3 = s2.map(m->m*2);//[8,16,4]
        int res = s3.reduce(0,(m,n)->m+n);
        System.out.println(res);*/

        /*Stream<Integer> st = list1.stream()
                .filter(n->n%2==0).
                map(n->n*2)
                .sorted();
        */

        int val = list1.stream()
                .filter(n->n%2==0).
                map(n->n*2)
                .reduce(0,(m,n)->m+n);
        System.out.println(val);


    }
}
