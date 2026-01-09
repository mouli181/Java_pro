package inheritance;

public class Parent {
    void display(){
        System.out.println("Parent method");
    }
}

class Child extends Parent{
    void data(){
        System.out.println("Child method");
    }
}

class Main{
    public static void main(String[] args) {
        Child c = new Child();
        c.data();
        c.display();
    }
}