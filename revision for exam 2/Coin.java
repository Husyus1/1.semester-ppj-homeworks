public class Coin {
    
    private int value;

    Coin(){
        this(0);
    }

    Coin(int value){
        this.value = value;  
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString(){
        return "Coin["+ value + "]";
    }

    public static Coin of(int v){

        Coin b = new Coin(v);
        
        return b;
    }

    Coin doubled(){

        Coin c = new Coin(value * 2);

        return c;
    }

    static int total(Coin[] a){

        int result = 0;
    
        for(int i = 0 ; i < a.length ; i++){

            result += a[i].getValue();

        }

        return result;
    }

    public static Coin biggest(Coin[] coins){
        
        int result = coins[0].getValue();

        int ind = 0;

        for(int i = 0 ; i < coins.length ; i++){
            if(coins[i].getValue() > result){
                result = coins[i].getValue();
                
               ind = i;
            }
        }
        return coins[ind];
    }

    public static Coin combine(Coin a, Coin b){

        int i = a.getValue();
        int o = b.getValue();
        
        Coin m = new Coin(o+i);

        return m;

    }
}
