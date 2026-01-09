package Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetEx {
    public static void main(String[] args) {
        Set<Integer> h = new TreeSet<>();
        h.add(40);
        h.add(20);
        h.add(30);
        h.add(40);
        h.add(10);
        System.out.println(h);

    }
}
