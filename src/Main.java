
class MyClass{
    int n;
    public MyClass(int n){
        this.n = n;
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       MyClass a = new MyClass(20);
       modify(a);
        System.out.println(a.n);
    }
    public static void modify(MyClass a){
        a.n = 30;
    }
}