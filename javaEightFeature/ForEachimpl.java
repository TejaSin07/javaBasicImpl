import java.util.*;
import java.util.function.Consumer;

class MyStream<T> {
    private List<T> list;

    public MyStream(List<T> list) {
        this.list = list;
    }

    // our own forEach implementation
    public void forEach(Consumer<? super T> action) {
        for (T element : list) {
            action.accept(element);  // apply consumer to each element
        }
    }
}

class Try {
    public static void main(String[] args) {
        List<Integer> al = Arrays.asList(85, 82, 89, 82, 89);

        MyStream<Integer> myStream = new MyStream<>(al);

        // using lambda
        myStream.forEach(a -> System.out.println(a));

        // using method reference
        myStream.forEach(System.out::println);
    }
}
