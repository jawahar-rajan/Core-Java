package Java8;

import java.util.function.Consumer;

public class ConsumerInterface {
    //takes input but doesn't return
    static void main() {
        Consumer<Integer> cons = (x) -> System.out.println(x);
        cons.accept(9);
    }
}
