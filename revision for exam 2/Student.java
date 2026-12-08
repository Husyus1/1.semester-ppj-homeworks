
public class Student{

    private String name;
    private int points;

    void setname(String name){
        this.name = name;
    }

    void addpoint(int p){
        if(p > 0 && p < 10) points += p;
    }

    int getpoint(){
        return points;
    }

    String getname(){
        return name;
    }

}
