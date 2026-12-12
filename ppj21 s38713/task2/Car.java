package task2;
public class Car {
    private String make;
    private int price;

    Car(String a , int b){
        this.make = a;
        this.price = b;
    }

    Car(String a){
        this.make = a;
    }

    @Override
    public String toString(){
        return "Made by " + make + " Price is " + price;
    }

    public String getMake(){
        return make;
    }

    public int getPrice(){
        return price;
    }
}
