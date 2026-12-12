package task3;

public class Child{
    private String name;
    private int numCandies = 2;

    Child(String a , int b){
        this.name = a;
        this.numCandies = b;
    }
    Child(String name){
        this.name = name;
    }

    @Override
    public String toString(){
        return "(" + name + ", " + numCandies +" candies )" ;
    }

    public void givesCandyTo(Child other){

        if(this.numCandies == 0){
            IO.print("No candy left to give");
        }

        else{
            this.numCandies--;
            other.numCandies++;
        }
    }

    public static Child getChildByName(Child[] children, String name){

        for(int i = 0 ; i < children.length ; i++){
            if(children[i].name.equals(name)){
                return children[i];
            }
        }
        return null;
    }

}