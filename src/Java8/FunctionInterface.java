package Java8;

import java.util.function.Function;

public class FunctionInterface {
    //takes something and work on it and returns something
    static void main() {
        Function<Integer,Integer> doubleIt = x->x*2;
        Function<Integer,Integer> tripleit = x->x*3;
        Function<Integer,Integer> res = doubleIt.andThen(tripleit);
        Function<Integer,Integer> res1 = doubleIt.compose(tripleit);
        System.out.println(res.apply(2));
        System.out.println(res1.apply(3));
        Function<Integer,Integer> i = Function.identity();
        System.out.println(i.apply(8));
    }
}
