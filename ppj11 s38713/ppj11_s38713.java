import java.util.Scanner;

void main(){
    Scanner scanner = new Scanner(System.in);

    IO.println("Enter task number:");
    int taskno = scanner.nextInt();

    switch (taskno) {
        case 1:
            task1();
            break;

        case 2:
            task2();
            break;

    
        default:
            IO.println("Wrong task number");
            break;
    }
}

/*Given a one-dimensional array of natural numbers, 
implement a code snippet that displays the arithmetic mean 
(of type double) of the even elements in the array, or 0 if 
there are no even elements. */
void task1(){

    int even = 0;
    int counter = 0;

    int[] arr = new int[5]; 

    //for give random numbers for arr 
    for( int i = 0 ; i < arr.length ; ++i){
        arr[i] = (int) (Math.random() * 10);
    }
    //for search even and odd numbers
    for(int l = 0 ; l < arr.length ; ++l ){
        if( arr[l] % 2 == 0 ){
            even = even + arr[l];
            counter++;
        }
    }
    
    if (even > 0 ){
    IO.println((double)even/counter);
    }
    else {
        IO.println(0);
    }
}


/*Define a two-dimensional, rectangular array of ints and then 
calculate and print the sum of all elements from the last column. 
No modifications of your program should be necessary when the array 
(in particular its dimensions) is modified. */

void task2(){
    Scanner scanner = new Scanner(System.in);

    IO.println("enter columb number");
    int column = scanner.nextInt();

    IO.println("Enter vertical lenght");
    int leng = scanner.nextInt(); 
    
    int sumfco = 0;

    int[][] arr = new int[leng][column];

    //for giving random values to array
    for(int i = 0 ; i < arr.length ; ++i ){
        for(int l = 0 ; l < arr[i].length ; ++l){
            arr[i][l] = (int)(Math.random() * 10);
        }
    }
    
    //finding the sum of the last columb 
    for(int s = 0 ; s < leng ; ++s ){
        sumfco = sumfco + arr[s][column - 1];
    }

    IO.println("sum of your column is:" + sumfco);

}