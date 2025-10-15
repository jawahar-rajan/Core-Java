package Java8;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class BiInterface {
    //BiPredicate, BiFunction, BiConsumer
    static void main() {
        BiPredicate<Integer, Integer> biPredicate = (x,y)-> (x+y)%2==0;
        System.out.println(biPredicate.test(2,4));
        BiFunction<String,String,Integer> biFunction = (x,y)->(x+y).length();
        System.out.println(biFunction.apply("j","kl"));
        BiConsumer<Integer,String> biConsumer = (x,y)->{
            System.out.println(x);
            System.out.println(y);
        };
        biConsumer.accept(9,"hg");
    }
}
