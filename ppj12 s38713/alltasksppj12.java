import java.util.Scanner;

void main(){

    Scanner scanner = new Scanner(System.in);
    
    IO.print("Enter Certain Task Number:");
    int taskno = scanner.nextInt();

    switch (taskno){
        case 1 -> task1();
        case 2 -> task4();
        case 3 -> task5();
        default ->  IO.println("Enter correct task number");
    
    };
}
 

/*Create a two-dimensional square array of ints (e.g. 8 × 8).
 Fill it with random values, then calculate the sum of the elements on 
 the main diagonal and the antidiagonal.*/
void task1(){
    
    int[][] t = new int[8][8];
    int main = 0;
    int anti = 0;

    for( int i = 0 ; i < t.length ; i++ ){
        for ( int l = 0 ; l < t[i].length ; l++ ){
            t[i][l] = (int) (Math.random() * 10);
            
            if(i == l){
            main = main + t[i][l];
            }
            if (i + l == t.length - 1) {
            anti = anti + t[i][l];
            }  
        }

    }
    IO.print("Sum of main diagonal: " + main);
    IO.println(" ");
    IO.print("Sum of Anti Diagonal: " + anti);
}

/*Define a two-dimensional rectangular array of 
ints and calculate the index of the row with the 
largest sum of elements and the index of the column 
with the smallest sum of elements. The program should 
work for any rectangular array. find biggest row and smallest colum sum
and print index numbers of them */

void task4(){

    Scanner scanner = new Scanner(System.in);

    IO.println("Enter Row Value:");
    int rows = scanner.nextInt();

    IO.println("Enter Column Value:");
    int columns = scanner.nextInt();

    int[][] arr = new int[rows][columns];        // ← önce satır, sonra sütun

    //for giving random int values to fill array 
    for( int i = 0 ; i < arr.length ; ++i ){
        for(int l = 0 ; l < arr[i].length ; ++l ){
            arr[i][l] = (int) (Math.random() *10);
        }
    }

    int sum_rows = Integer.MIN_VALUE;            // ← max için en küçükten başla
    int index_rows = 0;
    int sum_columns = Integer.MAX_VALUE;         // ← min için en büyükten başla
    int index_columns = 0;

    //find the biggest rows index
    for( int s = 0 ; s < arr.length ; ++s ){
        int rows_temp = 0;
        for( int o = 0 ; o < arr[s].length ; ++o ){
            rows_temp = rows_temp + arr[s][o];
        }
        if (sum_rows < rows_temp){
            sum_rows = rows_temp;
            index_rows = s;
        }
    }

    //find the smallest column index
    for(int r = 0 ; arr[0].length > r ; ++r){
        int columns_temp = 0;
        for( int q = 0 ; arr.length > q ; ++q){
            columns_temp = columns_temp + arr[q][r];   // ← [satır q][sütun r]
        }
        if (columns_temp < sum_columns){
            sum_columns = columns_temp;
            index_columns = r;
        } 
    }
    
    //Printing the values
    IO.println("Index of the row with the largest sum: " + index_rows);
    IO.println("Index of the column with the smallest sum: " + index_columns);
}

/*Create a class containing static functions:

static int maxOfThree(int a, int b, int c) returning the value 
of the greatest of three numbers passed to the function;

static int greatestDivisor(int n) returning the greatest divisor 
of n smaller than n (this will be 1 for prime numbers); 

In the main function test all these functions. 
Do not use any classes from packages other than basic java.lang.
You can assume that the functions will be 
invoked with positive arguments.*/

static int maxOfThree(int a, int b, int c){
    if(a >= b & a >= c){
        return a;    
    }
    if( b >= a & b >= c ){
        return b;
    }
      return c;
}

static int greatestDivisor(int n){
    
    int bigDivisor = 0; 
    
    for (int i = 1 ; i < n ; ++i ){
        if(n % i == 0){
            bigDivisor = i;
        }
    }
    return bigDivisor;
}

void task5(){
    IO.println(maxOfThree(12,15,30));
    IO.println(greatestDivisor(90));
}