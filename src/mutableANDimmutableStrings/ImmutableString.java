package mutableANDimmutableStrings;

public class ImmutableString {

    public static void main(String[] args) {

        // String is Immutable, that is unchangeable'

        String name = "wale";// (101) heap memory
        name = "john"; // (102)

        // Garbage collector
        // it is not changing from wale to john, instead it is creating another object in the heap memory
        // and as time goes on, the first object which is holding wale will be varnish and be eligible for
        // garbage collection

        // The mutable Sting in java are StringBuffer and StringBuilder

        StringBuilder st = new StringBuilder("hello wale");
        st = new StringBuilder("hello java");
        System.out.println(st);
    }
}
