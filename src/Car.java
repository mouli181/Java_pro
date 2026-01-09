public class Car {
    String name;
    String model;
    int price;

    public Car(String name,String model,int price){
        this.name = name;
        this.model = model;
        this.price = price;
    }

    public String toString(){
       return "Car name : " + name + " car model " + model + "car price " + price;
    }
}
