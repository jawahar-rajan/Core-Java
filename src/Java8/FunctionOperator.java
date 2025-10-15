package Java8;

import java.util.function.*;

public class FunctionOperator {
    static void main() {
        //same work
        Function<Integer,Integer> f = (x)->x*3;
        UnaryOperator<Integer> u = x->x*3;
        System.out.println(f.apply(4));
        System.out.println(u.apply(4));

        //same work
        BiFunction<Integer,Integer,Integer> b = (x,y)->x+y;
        BinaryOperator<Integer> bo = (x,y)->x+y;
        System.out.println(b.apply(4,8));
        System.out.println(bo.apply(4,8));
    }
}
