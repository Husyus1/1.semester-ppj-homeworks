public class Square{

    private double side;

    Square(double side){
        this.side = side;
    }

    Square(){
        this(1);
    }

    @Override 
    public String toString(){
        return "Square[" + side + "]";
    }

    public double getSide(){
        return side;
    }

    public double getArea(){
        return side * side;
    }

    public double getDiagonal(){
        return Math.sqrt(2) * side;
    }

    public double getPerimeter(){
        return 4*side;
    }

    public Square getDoubled(){        
        Square s2 = new Square(side*2);
        return s2;
    }

    public static double getTotalArea(Square[] sqs){
        double result = 0;
        for(int i = 0 ; i < sqs.length ; i++){
            result += sqs[i].side * sqs[i].side; 
        }
        return result;
    }

    public static Square getMax(Square[] sqs){
        double max_no = sqs[0].side;
        int ind = 0;
        for( int i = 0 ; i < sqs.length ; i++){
            if(sqs[i].side > max_no){
                max_no = sqs[i].side;
                ind = i;
            }
        }
        return sqs[ind];
    }
}