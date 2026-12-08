public class Square {

    private double side;

    public double getSide() {
        return side;
    }

    public double getArea(){
        return side * side;
    }

    public double getPerimeter(){
        return 4 * side;
    }

    @Override 
    public String toString(){
        return "Square" + String.format("%.4f" , side);
    }   

    
}
