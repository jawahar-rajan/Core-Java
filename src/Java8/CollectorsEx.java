package Java8;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class CollectorsEx {
    static void main() {
        List<String> list = Arrays.asList("Virat","Mesut","Ronaldo","Pheleps", "Roger","Max","Lebron");
        List<Integer> numList = Arrays.asList(1,2,3,4,3,4,5,6,5);

        //1. set
        Set<Integer> set = numList.stream().collect(Collectors.toSet());
        System.out.println(set);

        //2. list
        List<String> resList = list.stream().filter(x->x.length()>5).collect(Collectors.toList());
        System.out.println(resList);

        //3. joining
        String res = list.stream().collect(Collectors.joining(","));
        System.out.println(res);

        //4. summarizing data
        IntSummaryStatistics stats = numList.stream().collect(Collectors.summarizingInt(x->x));
        System.out.println("max : " +stats.getMax());
        System.out.println("min : "+stats.getMin());
        System.out.println("average : "+ stats.getAverage());
        System.out.println("count : "+stats.getCount());
        System.out.println("sum : "+stats.getSum());

        //Calculation
        Double d = numList.stream().collect(Collectors.averagingDouble(x->x));
        System.out.println(d);

        Long collect = numList.stream().collect(Collectors.counting());
        System.out.println(collect);

        //grouping
        Map<Integer, List<String>> collect1 = list.stream()
                .collect(Collectors.groupingBy(x -> x.length()));
        System.out.println(collect1);
        Map<Object, Long> collect2 = list.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println(collect2);
        Map<Integer, String> collect3 = list.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.joining(",")));
        System.out.println(collect3);
        TreeMap<Integer, Long> collect4 = list.stream()
                .collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.counting()));
        System.out.println(collect4);

        //Partition = group by true or false
        Map<Boolean, List<String>> collect5 = list.stream()
                .collect(Collectors.partitioningBy(x -> x.length() > 5));
        System.out.println(collect5);

    }
}
