public class Rect {
    Point ul;
    Point br;

    static Rect getRect(Point ul, int w, int h) {            
        Rect rect = new Rect();                               
        Point br = new Point();
        rect.br = br;
        rect.ul = ul;
        rect.br.y = ul.y -h; 
        rect.br.x = ul.x + w;                                   
        return rect;                                          
    }

    static Rect getContainingRect(Point[] p){

        Point UL = Point.getPoint(p[0].x, p[0].y);   
        Point BR = Point.getPoint(p[0].x, p[0].y);   

        for(int i = 0 ; i < p.length ; i++){
        
            if(p[i].y > UL.y){
                UL.y = p[i].y;
            }
            if(p[i].x < UL.x){
                UL.x = p[i].x;
            }
            
            if(p[i].y < BR.y){
                BR.y = p[i].y;
            }
            if( p[i].x > BR.x){
                BR.x = p[i].x;
            }
        } 

        Rect result = new Rect();
        
        result.ul = UL;
        result.br = BR;

        return result;


    }

    @Override
    public String toString() {
        return "UL=(" + ul.x + "," + ul.y + ") BR=(" + br.x + "," + br.y + ")";
    }


    void showInfo(){

        IO.print(toString());

    }

    
}