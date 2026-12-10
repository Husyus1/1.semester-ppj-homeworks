import java.util.Scanner;
import java.util.Arrays;
void main(){

Scanner sca = new Scanner(System.in);

int task_no = sca.nextInt();

    switch(task_no){
        case 1 -> task1();
        case 2 -> task2();
        case 3 -> task3();
        case 4 -> task4();
        default -> IO.print("Enter Correct Task No");
    }

}

public static String encode(String s){
    char[] a = s.toCharArray();          // String'i değiştiremeyiz, char dizisine çeviriyoruz
    char holder = 0;

    for(int i = 0 ; i < a.length ; i++ ){ // 1) ÖNCE: her harfe kendi index'ini ekle
        a[i] += i;                        // += gizli cast yapar, char olarak kalır
    }

    for(int i = 0 ; i <= (a.length % 2 == 0 ? a.length / 2 -1 : a.length / 2 ) ; i++){ // 2) SONRA: ters çevir
        holder = a[i];                    // baştakini sakla
        a[i] = a[a.length - 1 - i];       // DÜZELTME: -1 eklendi, karşıdaki eleman
        a[a.length - 1 - i] = holder;     // DÜZELTME: aynı -1 burada da
    }

    s = new String(a);                    // char dizisini tekrar String yap
    return s;
}

public static String decode(String s){

    char[] a = s.toCharArray();
    char holder = 0; 

    for(int i = 0 ; i <= (a.length % 2 == 0 ? a.length/ 2 -1 :a.length / 2 ) ; i++ ){

        holder = a[i];
        a[i] = a[a.length -1 -i] ;
        a[a.length -1 -i] = holder ;

    }

    for(int i = 0 ; i < a.length ; i++){
        
        a[i]-=i;

    }

    s = new String(a);
    return s;

}

void task1(){

}

static int [ ] diags ( int[][]arr ){

    int[] result = new int[(arr.length % 2 == 0 ? arr.length*2 : arr.length *2 -1 )];

    int count2 = 0;
    for(int i = 0 ; i < arr.length ; i++){

        result[i] = arr[i][i];
        count2++;

    }
    
    int count = arr[0].length -1; 
    for(int i = 0 ; i < arr.length ; i++){
        if (count == i){count-- ; continue;}
        result[count2] = arr[i][count];
        count--;
        count2++;
    }
    return result;
}

void task2(){



}

public static int count(int[] arr, int from, int what){
    if (from == arr.length)  return 0;

    if (arr[from] == what)return 1 + count(arr , from + 1 , what);
    return count(arr, from + 1, what);
}

void task3(){

}

public static int binSearchRec(int[] a, int what, int from, int to) {

    if (from > to) return -1;

    int mid = (to - from)/ 2 + from ;

    if(a[mid] == what) return mid;

    if(a[mid] < what) return binSearchRec(a, what, mid + 1, to);

    return binSearchRec(a, what, from, mid -1);
}

void task4(){
    
}