package javaEightFeature;

@FunctionalInterface
interface Test{
    void show();

    default void print(){
        System.out.println("hello");
    }

    // void printAdd(int i, int j);
}


@FunctionalInterface
interface SecondTest{
    int add(int a,int b);
}

public class LamdaDemo {
    public static void main(String[] args) {
        Test t = ()-> System.out.println("lamda method");
        t.show();
        t.print();

        SecondTest t2 = (a,b) -> {
            if(a+b > 10){
                return a+b;
            }
            else{
                return 11;
            }
        };
        int x = t2.add(82,86);
        System.out.println(x);
    }

}
