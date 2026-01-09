package List;

import java.util.ArrayList;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        System.out.println(a);
        a.add(10);

        List<String> b = new ArrayList<>();
        b.add("apple");
        b.add("orange");
        b.add("banana");
        b.add("apple");
        System.out.println(b);

        List l = new ArrayList();
        l.addAll(a);
        l.addAll(b);
        System.out.println(l);

        System.out.println(l.get(3));
        System.out.println(l.contains(20));
        l.remove("apple");
        System.out.println(l);

    }
}
