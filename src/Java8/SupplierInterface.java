package Java8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierInterface {
    //doesn't anything but returns
    static void main() {
        Supplier<Integer> sup = () -> 9;
        System.out.println(sup.get());
        //combined
        Predicate<Integer> predicate = x->x%2!=0;
        Function<Integer,Integer> function = x->x*10;
        Consumer<Integer> consumer = x -> System.out.println(x);
        if(predicate.test(sup.get())){
            consumer.accept(function.apply(sup.get()));
        }
    }
}
