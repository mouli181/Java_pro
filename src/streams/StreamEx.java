package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEx {
    public static void main(String[] args) {
//        Stream<String> s = Stream.of("a","b","c","d");
//        s.forEach(System.out::println);
//
//        Integer[] a = {10,20,30,40};
//        Stream<Integer> b = Arrays.stream(a);
//        b.forEach(System.out::println);

        List<String> friuts = Arrays.asList("apple","orange","mango","avacado");

        List<String> a = friuts.stream().filter(f -> f.startsWith("m")).
                collect(Collectors.toList());
        System.out.println(a);

        List<String> sort = friuts.stream().sorted().collect(Collectors.toList());
        System.out.println(sort);
    }
}
