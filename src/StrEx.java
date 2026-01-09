public class StrEx {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Jan");
        System.out.println(s);
        s.append("Lee");
        System.out.println(s);
        s.insert(3,"kun");
        System.out.println(s);
        s.reverse();
        System.out.println(s);
        System.out.println(s.length());
    }
}
