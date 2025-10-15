package Java8;

import java.util.Arrays;
import java.util.List;

public class MethodReference {
    //using method invoking method and without using lambda expression
    static void main() {
        List<String> list = Arrays.asList("Mesut","Ronaldo","Virat");
        list.forEach(x-> System.out.println(x));
        list.forEach(System.out::println);
    }
}
