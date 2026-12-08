import java.util.Arrays;
import java.util.Scanner;

void main(){
    
    Scanner sca = new Scanner(System.in);
    
    int Taskno = sca.nextInt();

    switch (Taskno){
        case 3 -> task3();
        default -> System.out.print(" Enter Correct Task_no ");
    } 

}

public static int fiboR(int n){
    if (n < 0) return 0;
    if(n <= 0 && n > 2) return n;

    int no = fiboR(n - 1);
    int no2 = fiboR(n - 2);
    return no + no2;
}

public static int fiboI(int a){

    if (a >= 0 && a < 2){
        return a;
    }
    int prev1 = 0;
    int prev2 = 1;
    int result = 0;

    for(int i = 1 ; i < a ; i++){
        
        result = prev1 +prev2;
        prev1 =prev2;
        prev2 = result;
    }

    return result;
}

public static int maxElem(int[] arr,int from){

    if(from != arr.length - 1) {
        if(arr[from] < maxElem(arr, from +1)){
            return maxElem(arr, from+1);
        }  
    }
    return arr[from];
}

public static int numEven(int[] a,int b){

    if(b != a.length){
        if(a[b] % 2 == 0){
            return 1 + numEven(a, b +1);
        }
        return 0 + numEven(a, b +1);
    }
    
    return 0;
}

public static void reverse(int[] arr, int from){
    int holder = arr[from];
    arr[from] = arr[arr.length - 1 - from];
    arr[arr.length -1 - from] = holder;
    
    
    if(from != (arr.length % 2 == 0?arr.length / 2 -1 : arr.length /2)){reverse(arr, from + 1);}

}

void task3 (){



}
