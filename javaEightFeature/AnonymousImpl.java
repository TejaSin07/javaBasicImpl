package javaEightFeature;

@FunctionalInterface  //annotation use for limitation
interface Test{
    void show();
    default void print(){
        System.out.println("print method");
    }
}



public class AnonymousImpl {
    public static void main(String[] args) {

        // Test t = new Test() {
        //     public void show(){
        //         System.out.println("welcome");
        //     }

        //     public void print(){
        //         System.out.println("hello");
        //     }
        // };
        // t.show();
        // t.print();
       
        // System.out.println(t);
        
        new Test() {
            public void show(){
                System.out.println("welcome");
            }
            public void print(){
                System.out.println("print method");
            }
        }.print();


         // Test t = new TestImpl();
        // t.show();
        //new TestImpl().show();
    }
}

class TestImpl implements Test {    //normal implementaion 
        public void show() {
            System.out.println("welcome");
        }      
}



