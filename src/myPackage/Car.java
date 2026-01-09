package myPackage;

public class Car {
    private String name;
    int price;

    public Car(String name,int price){
        this.name = name;
        this.price = price;
    }

    public void display(){
        System.out.println("Car name : " + name + " and price is " + price);
    }



}
