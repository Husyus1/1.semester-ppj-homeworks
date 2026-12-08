

import java.util.Scanner;

void main(){
    Scanner scanner = new Scanner(System.in);

    int choise = scanner.nextInt();

    switch (choise) {
        case 1 -> task3();
        
        default -> IO.println("Enter correct task number");       
    }

}

/*Write a static function which takes a two-dimensional array of ints, for example

java
int[][] arr = {{1, 3}, {3, 4, 5, 8}, {6, 8}, {1, 9, 6}};

and then creates and returns an array of size arr.length 
the elements of which are equal to maximum elements of subsequent 
‘rows’ of the array arr (of course, the program should work with any 
definition of this array). In the main function, test the created function. */
static int[] maxRows(int[][] arr){
    int[] result = new int[arr.length];
    int BIGno = 0;
    for(int i = 0 ; i < arr.length ; i++){
        BIGno = arr[i][0];
        for(int n = 0; n < arr[i].length ; n++){
           if (BIGno < arr[i][n]){
            BIGno = arr[i][n];
           }
        }
        result[i] = BIGno;
    }

    return result;
}

void task3(){


  
}