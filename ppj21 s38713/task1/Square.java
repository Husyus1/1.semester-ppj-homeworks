package task1;
public class Square {

    private double side;

    Square(double side){
        this.side = side;
    }
    
    double getSide(){
        return side;
    }

    double getArea(){
        return side * side;
    }

    double getPerimeter(){
        return 4.0*side;
    }

    @Override
    public String toString(){
        return "Square["+ side+"]";
    }

    public Circle getInscribedCircle(){
        Circle b =new Circle(side /2);
        return b;
    }  

    public Circle getCircumscribedCircle(){
        Circle b = new Circle((side*Math.sqrt(2.0))/2);
        return b;
    }
    
    Square(Circle b){
        double area_b = b.getArea();

        this.side = Math.sqrt(area_b);
    }

        public static Circle [ ] getCircles ( Square [ ] arr ){
        Circle[] result = new Circle[arr.length];
        
        for(int i = 0 ; i < arr.length ; i++){
            result[i] = new Circle(arr[i]);
        }

        return result;
    }
}
