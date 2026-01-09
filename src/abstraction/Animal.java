package abstraction;

abstract class Animal {

    abstract void data();

    public void display(){
        System.out.println("This is normal method in abstract class");
    }
}

class Dog extends Animal{
    void data(){
        System.out.println("Dog bark");
    }
}

class Main{
    public static void main(String[] args) {
        Animal a = new Dog();
        a.display();
        a.data();
    }
}