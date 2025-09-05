package javaEightFeature;

@FunctionalInterface
interface Test1{
    // int add(int a,int b);

    void printAdd(int a,int b);
}

class Demo3 {

    Demo3(int a ,int b){
        int c = a+ b;
        System.out.println(c);
    }

    Demo3(){

    }
    int sum(int a,int b){
        int c = a+b;
        return c;
    }

    static int sumSt(int a,int b){
        int c = a+b;
        return c;
    }

}

class helper{
     public static void main(String[] args) {
        // Demo3 d = new Demo3();
        // Test1 k = d::sum;
        // int y = k.add(2, 2);
        // System.out.println(y);
        // //OR

        // Test1 t = new Demo3()::sum;
        // int x = t.add(8,8);
        // System.out.println(x);

        // //static 
        // Test1 t2 = Demo3::sumSt;
        // int xst = t2.add(8,8);
        // System.out.println(xst);

        //constructor

        Test1 t3 = Demo3::new;
        t3.printAdd(8,9);
    }
}