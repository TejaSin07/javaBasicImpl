package javaEightFeature;

public class DefaultStaticDemo implements Test {

     
    public void show(){
        System.out.println("hi show method");
    }

    
    public static void main(String[] args) {
        Test t = new DefaultStaticDemo();
        t.show();
        Test.print();
    }
}

interface Test {

    default void show(){
        System.out.println("hi show method");
    }

    static void print(){
        System.out.println("print method");
    }
    
}
