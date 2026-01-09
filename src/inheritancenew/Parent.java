package inheritancenew;

public class Parent {
    void displayParent(){
        System.out.println("Hello from parent");
    }
}

class Child extends Parent{
    void displayChild(){
        System.out.println("Hello from child");
    }
}

class Main{
    public static void main(String[] args) {
        Child c = new Child();
        c.displayParent();
        c.displayChild();
    }
}