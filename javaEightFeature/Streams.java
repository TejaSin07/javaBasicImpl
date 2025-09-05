package javaEightFeature;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

class DemoSt{
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(85);
        al.add(82);
        al.add(89);
        al.add(82);
        al.add(89);
        System.out.println(al);
        Stream<Integer> s = al.stream();


        Consumer<Integer> c = a-> System.out.println(a);{
            s.forEach(c);
        }

        // or
        
        // s.forEach(a-> System.out.println(a));

        // //or 

        // al.stream().forEach(a-> System.out.println(a));


        // Predicate<Integer> p = a-> a%2 ==0;
        // Stream<Integer> s2 = s.filter(p);
        // Consumer<Integer> c = a -> System.out.println(a);
        // s2.forEach(c);

        // //or

        // al.stream().filter(a->a%2 ==0).forEach(a->System.out.println(a));
    }
}
