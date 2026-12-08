public class Pen {

    private String color;
    private int length;

    public Pen(String color , int length){
        IO.print("Pen(String,int)");
        this.color = color;
        this.length = length;
    }
    
    public Pen(String color){
        this(color , 15);
        IO.print("Pen(String)");      
    }

    public Pen(){
        this("blue" );
        IO.print("Pen()");
    }

    String getcolor(){
        return color;
    }

    int getlength(){
        return length;
    }

    @Override                          // "Object'teki toString'i yeniden yazıyorum" etiketi
    public String toString() {         // imza BİREBİR böyle: public, String döndürür, parametre yok
        return color + " " + length;   // yazdırmaz, String DÖNDÜRÜR
    }
}
