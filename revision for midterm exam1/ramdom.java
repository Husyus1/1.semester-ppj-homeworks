import java.util.Scanner;


static int[] reverse(int[] arr){
	
	int[] result = new int[arr.length];

    for(int i = 0 ; i < arr.length ; i++){
        result[i] = arr[arr.length - 1 -i ];
        
    }
    return result;
}


void main(){
    int taskno = 0;
    
    switch (taskno) {
        case 1 -> task1();
        case 2 -> task2();
    }


}


void task1(){
    Scanner scanner = new Scanner(System.in);
    int task = scanner.nextInt();
    switch (task){
        case 1 -> task1();
        default -> IO.println("Enter Right Value:");
    }

}

static int indexOfMax(int[] x){

    int max_no = x[0];
    int max_in = 0;
    for(int i = 0 ; i < x.length ; i++ ){
        if(max_no < x[i]){
            max_no = x[i];
            max_in = i;
        }
    }
    return max_in;
}
/*Write a program with this array:

java
int[][] a = {
    {1,2,3,4,5,6},
    {2,3,4,5,6,7},
    {3,4,5,6,7,8},
    {4,5,6,7,8,9}
};

Create a new 2D array res that has 2 fewer rows and 2 fewer columns than a. Compute the sizes from a (don't write 2 and 4 by hand). Print res.length and res[0].length.

Beklenen çıktı:

2
4

👉 Şimdi yap: Adım 1'i yaz, çalıştır, gönder. */

static void sumOfEachLine(int[][] a){
    for(int[] b : a){
        int Sumline = 0;
        for(int c : b){
            Sumline += c;
        }
        IO.println(Sumline);
    }

}
/*Soru 2
Same array a. Using only for-each loops, find and print the largest number in the whole array.

Beklenen çıktı:

9

Dikkat: başlangıç değerini nereden alacaksın? for-each index vermiyor ama a[0][0] yazmak serbest. */
static int printBigNo(int[][] a){
    int bigNo = a[0][0];
    for(int[] b : a){
        
        for(int c : b){
            if (bigNo < c){
                bigNo = c;
            }
        }
    }
    return bigNo;
}

/*Soru 3 (referans konusu)
Same array a. Using only a for-each loop, double the first 
element of every row (change the array itself). Then print 
the whole array with Arrays.deepToString(a).

Beklenen çıktı:

[[2, 2, 3, 4, 5, 6], 
[4, 3, 4, 5, 6, 7], 
[6, 4, 5, 6, 7, 8], 
[8, 5, 6, 7, 8, 9]]

Bu tek döngüyle yapılıyor. Az önce konuştuğumuz kuralı hatırla: 
hangi değişkene [ ] ile yazarsan dizi değişir? */

    static int[][] dubleFirst(int[][] a){
        for (int[] r : a){
            r[0] *= 2;
        }
        return a;
    }


public static void task2(){
    int[][] a = {
    {1,2,3,4,5,6},
    {2,3,4,5,6,7},
    {3,4,5,6,7,8},
    {4,5,6,7,8,9}
    };



}