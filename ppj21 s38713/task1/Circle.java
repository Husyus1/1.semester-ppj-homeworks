package task1;
public class Circle {
    
    private double radius;

    Circle(double radius){

        this.radius = radius;

    }

    double getRadius(){
        return radius;
    }

    double getPerimeter(){
        return 2*Math.PI*radius;
    }

    double getArea(){
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public String toString(){
        return "Circle[" + radius + "]";
    }

    public Square getCircumscribedSquare(){
        Square b = new Square(radius*2);
        return b;
    }

    public Square getInscribedSquare(){
        Square b = new Square(radius * 2/Math.sqrt(2.0));
        return b;
    }

    Circle(Square b){

        double area_b = b.getArea();

        this.radius = Math.sqrt(area_b) / Math.sqrt(Math.PI);  
    }

    
    public static Square [] getSquares ( Circle [ ] arr ){
        int length = arr.length;
        Square[] result = new Square[length];

        for(int i = 0 ; i< arr.length ; i++){
            result[i] = new Square(arr[i]);
        }

        return result;
    }
}