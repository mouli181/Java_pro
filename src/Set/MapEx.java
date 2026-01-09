package Set;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapEx {
    public static void main(String[] args) {
        Map<Integer,String> h = new TreeMap<>();
        h.put(3,"Ranjith");
        h.put(4,"Dinesh");
        h.put(2,"Arvind");
        h.put(1,"Balu");
        System.out.println(h);

    }
}
