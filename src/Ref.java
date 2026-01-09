class Number{
    int num;

    public Number(int num){
        this.num=num;
    }
}

public class Ref {
    public static void main(String[] args) {
        Number n = new Number(10);
        display(n);
        System.out.println(n.num);
    }
    public static void display(Number n){
        n.num = 30;
    }
}


