package Java8;

import java.util.function.Predicate;

public class PredicateInterface {
    //functional interface which returns boolean
    static void main() {
        Predicate<Integer> isEven = x -> x%2==0;
        System.out.println(isEven.test(4));
        Predicate<String> st = x -> x.startsWith("J");
        Predicate<String> et = x -> x.endsWith("r");
        Predicate<String> and = st.and(et);
        System.out.println(and.test("Jawahar"));
    }
}
