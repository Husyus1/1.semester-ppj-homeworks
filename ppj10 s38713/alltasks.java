import java.net.IDN;
import java.util.Scanner;

void main(){
    //task1();
    //task2();
    // task3();
    //task07();
    task08();
}


/*void task1(){
    
    Scanner scanner = new Scanner(System.in);
    
    int n = scanner.nextInt();
    
    while(n=0){
        int n & 1 = nextnumber; 
        if (nextnumber ){


        }


    } 




}*/

/*void task2(){
    
    Scanner scanner = new Scanner(System.in);
    
    IO.println("Enter Day:");
    int day = scanner.nextInt();
    
    IO.println("Enter Month:");
    int month = scanner.nextInt();
    
    int resultday = 0;
    int i = 1;
    
    while(i <= month){
    if( month == 1 || month == 3 || month == 5 || month == 7 || month == 8||  month == 10 ||month == 12){
        resultday = resultday + 31; 
        i++;
    }
    else if(month == 4 || month == 6 || month == 9 || month == 11){

        resultday = resultday + 30; 
        i++;
    }
    else{
        resultday = resultday + 28; 
        i++;
    }
    
    }
    IO.println("Result:" + resultday);

}*/

/*void task3(){

    Scanner scanner = new Scanner(System.in);

    IO.print("Enter Number:");
    int number = scanner.nextInt();

    int steps = 1;
    int result = 0;
    while(steps <= number){
        if(number % steps < 1 ){
            steps++;
            result++;
        }
        else{
            steps++;
        }
    }
    IO.print("This Number Has" + " " + result + " " + "Divisors");
}*/

/*Declare an array of double elements with a size of 10. Then:

fill the array with random numbers in the range [0, 100),
display the entire array on the screen,
display all the even-numbered array elements,
display all the odd-numbered array elements in reverse order. */
/*void task07(){

    double[] arr = new double[10];

    for ( int i = 0 ; i < arr.length ; i++ ){

        arr[i] = Math.random() * 100;
        IO.print(arr[i] + " ");
    }

    IO.println();

    for ( int i = 0 ; i < arr.length ; i += 2 ){
        
        IO.print(arr[i] + " ");

        }
    
    IO.println();
    
    for ( int l = arr.length - 1 ; l >= 0 ; l -= 2){
       IO.print(arr[l] + " ");
    }
}*/

/*Write a program which finds the difference between 
the maximum and minimum elements of a given array. */
void task08(){

    int[] arr = {-1 ,4 , 5, 20 ,-10};
    int min = arr[0];
    int max = arr[0];

    for(int i = 0 ; i <= arr.length -1 ; i++ ){
        if(min > arr[i]){
            min = arr[i];
        }
        if(max < arr[i]){
            max = arr[i];
        }
    }
    IO.print( max - min );
}