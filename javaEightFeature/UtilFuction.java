package javaEightFeature;

import java.util.function.Function;


// class Demo{
//     public static void main(String[] args) {
//         Function<Integer,Integer> k = a-> a*a*a;
//         int x = k.apply(6);
//         System.out.println(x);
//     }
// }


// class Demo{
//     public static void main(String[] args) {
//         Function<String,String> t = s-> s.toUpperCase();
//         String x = t.apply("welcome");

//         System.out.println(x);
//     }
// }


class Demo{
    public static void main(String[] args) {
        Function<String,Integer> t = s-> s.length();
        int x = t.apply("welcome");
        System.out.println(x);
    }
}