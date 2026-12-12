package task2;
public class Person {
    private String name;
    private Car car;

    @Override
    public String toString(){
        return "Name : " + name + "Car : " + car;
    }

    Person(String name, Car car){
        this.car = car;
        this.name = name;
    }

    Person(String name){
        this.name = name;
        this.car = null;
    }

    public Car getCar(){
        return car;
    }

    public String getName(){
        return name;
    }

    static Car[] getCars(Person[] a){

        int length = 0;
        for(int i = 0 ; i < a.length ; i++ ){
            if(a[i].car != null){
                length++;
            }
        }
        Car[] b = new Car[length];
        int indB = 0;
        for(int i = 0 ; i < a.length ; i++ ){
            if(a[i].car != null){
                b[indB++] = a[i].car;
            }
        }
        return b;
    }

    static Car[] expensiveCars(Person[] a , int min){

        int length = 0;
        for(int i = 0 ; i < a.length ; i++){
            if( a[i].car != null && min < a[i].car.getPrice()){
                length++;
            }
        }
        Car[] result = new Car[length];
        int indR = 0;
        for(int i = 0 ; i < a.length ; i++){
            if(a[i].car != null && min <= a[i].car.getPrice()){
                result[indR++] = a[i].car;
            }
        }
        return result;
    }

    static int getPrice(Person[] a , String b){

        for(int i = 0 ; i < a.length ; i++ ){
            if (b.equals(a[i].getName())){
                if(a[i].getCar() == null ){
                    return -1;
                }
                return a[i].car.getPrice();
            }
        }
        return -2;
    }
}
