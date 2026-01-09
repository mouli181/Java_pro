package generics;

public class GenEx {
    public <T> void print(T[] a){
        for(T b : a){
            System.out.println(b);
        }
    }

    public static void main(String[] args) {
        Integer[] numbers = {10,20,30,40};
        String[] fruits = {"apple","orange","banana"};
        Double[] d = {20.5,30.5};
        GenEx g = new GenEx();
        g.print(numbers);
        g.print(fruits);
        g.print(d);
    }
}
