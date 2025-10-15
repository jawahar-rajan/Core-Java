package Java8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streams {
    // java8 -> minimal code, functional coding, lambda expression, stream
    //sequence of elements supporting declarative and functional programming
    //source -> intermediate -> terminal operations
    static void main() {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);//source
        terminalOperations();
        IntermediateOperations();
    }
    public static void IntermediateOperations(){
        //convert one stream to another stream
        //they are lazy, meaning they don't invoke until terminal operations is invoked
        List<String> list = Arrays.asList("Virat","Mesut","Ronaldo","Pheleps", "Roger");
        List<Integer> list1 = Arrays.asList(1,2,3,4,5,6,7,8,9);
        //1. filter
        Stream<String> stream3 = list.stream().filter(x->x.length()>5);

        //2. map
        Stream<String> stream2 = list.stream().map(x->x.toLowerCase());

        //3. sorted
        Stream<String> stream = list.stream().sorted();
        Stream<String> stream1 = list.stream().sorted((a, b)->a.length() - b.length());

        //distinct
        Stream<String> stream4 = list.stream().distinct();

        //skip
        Stream<String> stream5 = list.stream().skip(3);

        //limit
        Stream<String> stream6 = list.stream().limit(2);

        //max, min
        String s1 = list.stream().max((x,y)->x.length()-y.length()).get();
        System.out.println(s1);
        String s2 = list.stream().min(Comparator.naturalOrder()).get();
        System.out.println(s2);
    }

    public static void terminalOperations(){
        List<String> list = Arrays.asList("Virat","Mesut","Ronaldo","Pheleps", "Roger");

        //1. collect
        Set<String> set = list.stream().filter(x->x.length()>5).collect(Collectors.toSet());
        System.out.println(set);

        //2. forEach
        list.stream().map(x->x.toLowerCase()).forEach(System.out::println);

        //3. reduce
        String res = list.stream().reduce((x,y)->x+" "+y).get();
        System.out.println(res);

        //4. count
        Long count = list.stream().filter(x->x.length()>5).count();
        System.out.println(count);

        //5. anyMatch, allMatch, noneMatch
        boolean b = list.stream().anyMatch(x->x.length()>3);
        boolean b1 = list.stream().allMatch(x->x.length()>3);
        boolean b2 = list.stream().noneMatch(x->x.length()<3);
        System.out.println(b + " : " +b1 + " : " +b2);

        //findFirst, findAny
        String s = list.stream().findFirst().get();
        String s1 = list.stream().findAny().get();
        System.out.println(s + " : " +s1);

    }
}
