import java.util.Scanner;
import java.util.Arrays;

void main(){
    Scanner sca = new Scanner(System.in);

    int task_no = sca.nextInt();
    switch (task_no) {
        case 1 -> task1();
    }
}

static boolean isSameshape(int[][] a, int[][] b){
    if (a.length != b.length){
        return false;
    }
    for(int i = 0 ; i < a.length ; i++){
            if (a[i].length != b[i].length){
                return false;
        }
    }
    return true;
}

static boolean isSame(int[][] a , int[][] b){
    if(isSameshape(a, b) == false){
        return false;
    }
    for(int i = 0 ; i < a.length ; i++){
        for(int c = 0 ; c < a[i].length ; c++){
            if(a[i][c] != b[i][c]){
                return false;
            }
        }
    }
    return true;
}
void task1(){

}

static int[][] inner(int[][] a){
    if(a.length < 2 | a[0].length < 2){
        return a;
    }
    int[][] result = new int[a.length - 2][a[0].length - 2];

    for(int i = 0 ; i < result.length ; i++){
        System.arraycopy(a[i+1], 1 , result[i], 0, a[i].length - 2);
    }
    return result;

}

static int[][] trans(int[][] a){
    int[][] result = new int[a[0].length][a.length];

    for(int i = 0 ; i < result.length ; i++ ){
        for(int t = 0 ; t < result[0].length ; t++){
            result[i][t] = a[t][i];
        }
    }
    return result;
}

static int[][] rotate(int[][] a) {
    int[][] result = new int[a[0].length][a.length];   // 5x3 -> 3x5: boyutlar yer değiştirir (seninki doğruydu)

    for (int i = 0; i < result.length; i++) {          // i = sonucun satırı = orijinalin SÜTUNU (0..2)
        for (int t = 0; t < result[0].length; t++) {   // t = sonucun sütunu, soldan sağa normal sayılır (0..4)
            result[i][t] = a[a.length - 1 - t][i];     // satırı ALTTAN yukarı oku: t=0 -> a[4], t=1 -> a[3] ... t=4 -> a[0]
        }                                              // "-1" çünkü son satırın index'i 4 (a.length 5)
    }
    return result;
}