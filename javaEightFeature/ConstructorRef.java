package javaEightFeature;

import java.util.function.BinaryOperator;

interface Test {
    void add(int a,int b);
}
class Demo{
    Demo(int a,int b){
        int c = a+ b;
        System.out.println(c);;
    }
    Demo(){

    }

    int sum(int a,int b){
        int c = a+ b;
        return c;
    }

    public static void main(String[] args) {
        Test t = Demo:: new;
        t.add(18,99);

        Demo d = new Demo();
        BinaryOperator<Integer> bo =  d::sum;
        int x = bo.apply(23, 49);
        System.out.println(x);

    }
}
