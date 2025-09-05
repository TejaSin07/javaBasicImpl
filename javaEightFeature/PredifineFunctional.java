package javaEightFeature;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;

class Demo2 {
    public static void main(String[] args) {
        
        Consumer<String> c = s-> System.out.println(s);
        c.accept("welcome");
   
    }
}


// class Demo2 {
//     public static void main(String[] args) {  
//         Supplier<Integer> s = () -> 10;
//         int x = s.get();
//         System.out.println(x);
//     }
// }

// class Demo2 {
//     public static void main(String[] args) { 
//         BinaryOperator<Integer> bo = (a,b) -> a*b;
//         int x = bo.apply(9,7);
//         System.out.println(x);
//     }
// }

class Demo5 {
    public static void main(String[] args) { 
        BiFunction<Integer,Float,Float> bf = (a,b) -> a+b;
        float f = bf.apply(24,93.3f);
        System.out.println(f);
    }
}


