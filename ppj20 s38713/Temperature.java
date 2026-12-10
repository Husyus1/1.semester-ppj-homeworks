class Temperature{
    
    private double t1;

    Temperature(double t1 , char temp){//temp will be equal to celsius
        
        if (temp == 'C'){
            this.t1 = t1;
        }

        if(temp == 'K'){
            this.t1 = t1 - 273.15;
        }

        if(temp == 'F'){
            this.t1 =  5./9 * ( t1 - 32);
        }

    }

    public double getInC(){
        return this.t1;
    }

    public double getInF(){
        return  9./5* t1 + 32;
    }

    public double getInK(){
         return t1 + 273.15;
    }


}