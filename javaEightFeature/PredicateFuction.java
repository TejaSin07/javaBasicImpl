package javaEightFeature;

import java.util.function.Predicate;

public class PredicateFuction {
    public static void main(String[] args) {
        Predicate<Integer> p = a -> a%2 ==0;
        boolean b = p.test(98);
        if(b){
            System.out.println("even number");
        }
        else{
            System.out.println("odd number");
        }
    }
}

// public class PredicateFuction {
//     public static void main(String[] args) {
//         Predicate<String> p = s -> s.endsWith(".java");
//         boolean b = p.test(args[0]);
//         if(b){
//             System.out.println("given file is java file");
//         }
//         else{
//             System.out.println("not a java file");
//         }
//     }
// }
