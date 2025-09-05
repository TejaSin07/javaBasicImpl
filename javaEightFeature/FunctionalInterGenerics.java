package javaEightFeature;


interface Test<T>{
    T add(T a,T b);
}

interface Test2<T,U,V>{
    U add(T a,U b);
}

public class FunctionalInterGenerics {
    public static void main(String[] args) {
        Test<Integer> t = (a,b)-> a+b;  //1
        int x = t.add(6,2);
        System.out.println(x);
        
        Test2<Integer,Float,Float> t2 = (a,b)-> a+b;  //2
        float x2 = t2.add(6,2.4f);
        System.out.println(x2);

    }
}
