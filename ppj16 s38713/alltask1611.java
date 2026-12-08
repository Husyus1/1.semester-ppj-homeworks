void main(){
    int task = 0;
    switch (task){
    case 1 ->   task1();
    case 2 ->   task2();
    case 3 ->   task3();
    }
}

static void printArr(int[] arr){
    for( int i = 0 ; i < arr.length ; i++ ){
        IO.print(arr[i]);
    }
}

static int numOdd(int[] arr){
    int count = 0; 
    for (int i = 0 ; i < arr.length ; i++){
     if (arr[i] % 2 == 0){
        count++;
     }   
    }
    return count;
}
static int numEven(int[] arr){
    int count = 0;
    for (int i = 0 ; i < arr.length ; i++){
        if (arr[i] % 2 == 1 ){
            count++;
        }
    }
    return count;
}
static int[][] getOddEven(int arr[]){
    int[] odd = new int[numOdd(arr)];
    int odd_in = 0;
    for(int i = 0 ; i < arr.length ; i++){
        if ( arr[i] % 2 == 0 ){
            odd[odd_in] = arr[i];
            odd_in++;  
        }
    }
    int[] even = new int[numEven(arr)];
    int even_in = 0;
    for(int i = 0 ; i < arr.length ; i++){
        if ( arr[i] % 2 == 1 ){
            even[even_in] = arr[i];
            even_in++;  
        }
    } 
    return new int[][]{odd, even};
}

static int[] getMinMaxInd (int[] arr){
    int max = arr[0];
    int max_in = arr[0];
    for (int i = 0 ; i < arr.length ; i++){
        if (arr[i] > max){
            max_in = i;
            max = arr[i];
        }      
    }
    int min = arr[0];
    int min_in = 0;
        for (int i = 0 ; i < arr.length ; i++){
        if (arr[i] < min){
            min_in = i;
            min = arr[i];
        }      
    }
    return new int[]{min_in , max_in};
}

void task1(){

int [] a = {-1, 9, 3, 0,-3, 2, 4};
System.out.print("array: ") ;
printArr(a) ;
System.out.println(" odd: " + numOdd(a)) ;
System.out.println("even: " + numEven(a)) ;
int [] indMinMax = getMinMaxInd(a) ;
System.out.println("Index of min: " + indMinMax[0]) ;
System.out.println("Index of max: " + indMinMax[1]) ;
int [ ] [ ] res = getOddEven(a);
System.out.print(" odd elements: ") ;
printArr(res [0]) ;
System.out.print("even elements: ") ;
printArr(res [1]); 

}
static int[] add(int[] a, int elem) {
    int[] arr = new int[a.length + 1];           
    int index = 0;
    while (index < a.length && a[index] < elem) { // ÖNCE dizinin içinde miyim? sonra a[index]'e bak
        index++;                                  // && soldaki false ise sağdakini okumaz -> exception yok
    }                                             // index = elem'in gireceği kutu

    System.arraycopy(a, 0, arr, 0, index);        // elem'den küçükler: a[0..] -> arr[0..], index tane
    arr[index] = elem;                            // elem kendi yerine
    System.arraycopy(a, index, arr, index + 1,    // geri kalanlar: a[index..] -> arr[index+1..]
                     a.length - index);           // kaç tane kaldı: toplam - önden kopyalanan
    return arr;
}

static int[] delIndex(int[] a, int e){
    
    int[] result = new int[a.length -1];
    System.arraycopy(a, 0, result,0,e );
    System.arraycopy(a, e + 1, result, e,result.length - e );
    return result;
}

static int[] delFirst(int[] a, int e){
    for(int i = 0 ; i < a.length ; i++){
        if(a[i] == e){
            a = delIndex(a, i);
            break;
        }
    }
    return a;
}

static int[] delLast(int[] a, int b ){
    int ind = -1;

    for( int i = 0 ; i < a.length ; i++){
        if(a[i] == b){
            ind = i;
        }
    }
    if(ind == -1){
        return a;
    }
    a = delIndex(a, ind);
    return a;
}

static int[] delAll(int[] a ,int b){
    
    int[] result = a;
    
    for (int i = 0; i < a.length; i++) {   // a hiç değişmiyor, sadece 7'leri SAYMAK için
        if (a[i] == b) {
            result = delFirst(result, b);        // ? = şimdiye kadar silinmiş hâli tutan dizi
        }
    }
    
    return result;
}

static void info(int[] a){

    IO.print("Length " + a.length + " :");
    
    IO.print(" [ ");

    for(int i = 0 ; i < a.length ; i++){
        IO.print(a[i] + " ");
    }

    IO.print("] ");
    IO.println(" ");

}

static void task2() {
    int[] a = {};
    info(a);            // line 1

    a = add(a, 4);
    a = add(a, 1);
    a = add(a, 3);
    a = add(a, 7);
    a = add(a, 4);
    a = add(a, 2);
    a = add(a, 7);
    a = add(a, 4);
    a = add(a, 8);
    a = add(a, 7);
    a = add(a, 4);
    a = add(a, 5);
    info(a);            // line 2

    a = delIndex(a, 2);
    a = delLast(a, 7);
    a = delFirst(a, 7);
    info(a);            // line 3

    a = delAll(a, 4);
    info(a);            // line 4
}

static boolean isRectangular(double[][] arr) {
    int cols = arr[0].length;              // referans: ilk satırın boyu

    for (int i = 0; i < arr.length; i++) { // ilk satırı zaten aldık, ondan sonrakilere bak
        if (arr[i].length != cols) {        // bu satır referanstan FARKLI mı?
            return false;                      // bir tane bile farklıysa -> cevap belli, hemen çık
        }
    }
    return true;                              // buraya geldiysek hiçbiri farklı değildi
}


static boolean isSquare(int[][] a){
    int cols = a.length;

    for(int i = 0 ; i < a.length ; i++){
        if(cols == a[i].length){
            continue;
        }
        else{
            return false;
        }
    }

    return true;

}

static boolean isSymmetric(int[][] a){
    if (isSquare(a) == false){
        return false;

    }
    for(int i = 0 ; i < a.length ; i++){
        for(int b = 0 ; b < a[i].length ; b++){
           
            if (a[i][b] != a[b][i]){
                return false;
            }
        }
    }
    return true;
}


void task3(){

}