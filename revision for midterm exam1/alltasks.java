import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);
    IO.print("Enter the task number: ");
    int choice = scanner.nextInt();

    switch (choice) {               // girilen numaraya göre task seçilir
        case 1 -> task01();
        case 2 -> task02();
        case 3 -> task03();
        case 4 -> task04();
        case 5 -> task05();
        case 6 -> task06();
        case 7 -> task07();
        case 8 -> task08();
        case 9 -> task09();
        case 10 -> task10();
        case 11 -> task11();
        case 12 -> task12();
        case 13 -> task13();
        case 14 -> task14();
        case 15 -> task15(); 
        case 16 -> task16();
        case 17 -> task17();
        case 18 -> task18();
        case 19 -> task19();    
        case 20 -> task20();
        case 21 -> task21();
        default -> IO.println("No such task");
    }
}


void task01(){

    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Enter Some 4 digit number:");
    int n = scanner.nextInt();

    System.out.println(n%100);
    System.out.println((n/100));
}

void task02(){
    Scanner scanner = new Scanner(System.in);

    IO.print("Throw Some Numbers:");
    int x = scanner.nextInt();

    int n = x & 0b0100;
    int b = n >> 2;

    IO.println("Your second bit from right hand side: "+ b);
}

void task03(){
    Scanner scanner = new Scanner(System.in);

    IO.print("Throw Some Numbers:");
    int n = scanner.nextInt();

    if(n > 0){
        IO.println("Positive");
    }
    else if(n == 0){
        IO.println("Zero");
    }
    else{
        IO.println("Negative");
    }
}

/*Given int a = 7, b = 12; use the ternary operator (? :)
not if, to store the smaller value in a variable min, then print it.

Expected output: 7 */
void task04(){

    Scanner sca = new Scanner(System.in);
    
    IO.print("Give value Int:");
    int a = sca.nextInt();
    IO.println("Give Second Value:");
    int b = sca.nextInt();

    int min = (a > b) ? b : a ; 

    IO.println("Smaller number is:  "+min);

}

/*Read a day number (1–7) and use a switch expression (arrow form ->) to store the day name in a 
String, then print it. 1 = Monday … 7 = Sunday. Any other number → Invalid day.

Example: 3 → Wednesday */
void task05(){

    Scanner sca = new Scanner(System.in);

    IO.print("Enter a Day Number:");
    
    int day_no = sca.nextInt();

    String d = switch (day_no) {
        case 1 -> "monday" ;
        case 2 -> "tuesday";
        case 3 -> "wendesday";
        case 4 -> "thursday";
        case 5 -> "friday";
        case 6 -> "saturday";
        case 7 -> "sunday";
        default -> "invalid number";

    };

    IO.println(d);

}

/*Use a for loop to print all even numbers from 1 to 10 on one line, separated by spaces.

Expected output: 2 4 6 8 10 */
void task06(){

    Scanner sca = new Scanner(System.in);

    IO.print("Enter Number:");
    int number = sca .nextInt();

    for(int steps = 1 ; steps <= number ; steps++){
        if ( steps % 2 == 0 ){
            IO.print( steps + " " );
        }

    }
}

/*Start with int n = 1;. Use a while loop: as long as n is at most 100, print n and then
double it.

Expected output: 1 2 4 8 16 32 64 */
void task07(){

    Scanner scanner = new Scanner(System.in); 

    IO.println("Enter Starting Number:");
    int n = scanner.nextInt(); 

    IO.print(n+(" "));

    while (n <= 50){
       int result = n * 2;
        if (n <= 100){
        
        n = result;
       
        IO.print(result + " ");
       }
    }


}

/*Given int k = 10; write a do–while loop that prints k and then increases it by 1, with the
condition k < 10.

What does it print? Run it and check.

Explain in one sentence why: what would a normal while loop with the same condition print? */
void task08(){

    Scanner scanner = new Scanner(System.in);

    IO.print("Enter a number:");
    int k = scanner.nextInt();

    do{
        IO.print(k + " ");
        k++;

    }while (k <= 10);

}

/*Create the array int[] ages = {18, 20, 25};

Print the second element.
Change the third element to 30, then print it.

Expected output:

20
30 */
void task09(){

    int[] nums ={18,20,25};

    IO.println(nums[1]);
    
    nums[2] = 30;
    IO.println(nums[2]);
}

/* Create the array int[] arr = {3, 7, 1, 9, 4}; and print:

its length,
its first element,
its last element. Use arr.length, don’t write 4 directly.

Expected output:

5
3
4*/
void task10(){
    int[] arr = {3, 7, 1, 9, 4};

    IO.println(arr.length);
    IO.println(arr[0]);
    IO.println(arr[arr.length - 1]); 


}

/*Create the array int[] arr = {5, 10, 15, 20, 25, 30};

Print all elements on one line, separated by spaces.
Then print the sum of all elements.

Expected output:

5 10 15 20 25 30
Sum: 105 */
void task11(){
    int[] arr = {5, 10, 15, 20, 25, 30};

    int sum = 0;

    for (int i=0 ; i < arr.length ; i++ ){
       
        IO.print(arr[i]+" ");

          sum = sum + arr[i];
    }
        IO.println("Sum: " + sum);
}

/*Create an array of 5 ints. Fill it with random dice rolls (whole numbers from 1 to 6, both 
included), then print the whole array on one line.

Example output (random, yours will differ):

3 6 1 1 4 */
void task12(){
    int[] arr = new int[5];

    for( int i = 0 ; i < arr.length ; i++ ){

        arr[i] = (int)(Math.random() * 6) + 1;
        IO.print(arr[i] + " ");

    }

}

/*Create the array int[] arr = {10, 20, 30, 40, 50, 60, 70};

Print it in reverse order.
On a new line, print only the elements at indices 1, 3, 5 (every second element, starting from 
index 1).

Expected output:

70 60 50 40 30 20 10
20 40 60 */
void task13() {
    int[] arr = {10, 20, 30, 40, 50, 60, 70};

    // 1) tersten: son indeksten (length - 1) başla, 0'a kadar azalt
    for (int i = arr.length - 1; i >= 0; i--) {
        IO.print(arr[i] + " ");
    }
    IO.println();   // alt satıra geç

    // 2) indeks 1, 3, 5: 1'den başla, 2'şer artır
    for (int i = 1; i < arr.length; i += 2) {
        IO.print(arr[i] + " ");
    }
}


void task14(){
    Scanner sca = new Scanner(System.in);

    int noserch = sca.nextInt();

    int[][] arr2d = {
        {1,2,3},
        {4,5,6}
    };

    for(int i = 0 ; i < arr2d.length ; i++ ){
        for(int l = 0; l < arr2d[i].length ; l++ ){
         if(arr2d[i][l] == noserch){
            IO.println(noserch);
            IO.println(i+1);
            IO.println(l+1);
         }       
        }

    }




}

/*Write a static function int add(int a, int b) that returns the sum of 
a and b. In main, call it with 3 and 5, and print the result.
Expected output: 8 */

static int add (int a , int b){
        int sum_two_no = a + b;
        return sum_two_no;
    }

void task15(){
    Scanner scanner = new Scanner(System.in);

    IO.println("Enter 2 values");
    int a = scanner.nextInt();
    int b = scanner.nextInt();
    
    IO.println("Numbers Sum is " + add(a,b));

}

/*Write a static function boolean isEven(int n) that returns
true if n is even and false otherwise. In main, print isEven(4) and isEven(7).

Expected output:

true
false */

static boolean isEven (int n){
    boolean answer = n % 2 == 0;
    return answer;
}

void task16(){
    Scanner scanner = new Scanner(System.in);

    IO.print("Enter a value to check if its even or not");
    int n = scanner.nextInt();
    IO.println(" ");
    IO.println(isEven(n));


}

/*Write static void printDivisors(int n) that prints all divisors 
of n that are smaller than n, on one line.

Example: printDivisors(12) → 1 2 3 4 6*/


static void printDivisors(int n){
    
    for(int i = 1 ; i < n ; i++ ){

        if ( n % i == 0 & i != n ){
            
            IO.print(i);

        }

    }

} 

void task17(){

    Scanner scanner = new Scanner(System.in);

    IO.println("Enter a number to see it's divisors");
    int n = scanner.nextInt();
    
    printDivisors(n);

}


static int sumDivisors(int n){
    int sum = 1;

    for(int i = 2 ; i <= ( n - 1 ) ; i++ ){
        if( n % i == 0 ){
            sum = sum + i;
        }
    }

    return sum;
} 


void task18(){
    Scanner scanner = new Scanner(System.in);
    
    IO.print("Enter a int value to see of it divisors sum");
    int n = scanner.nextInt(); 

    IO.println(" ");

    IO.print(sumDivisors(n));
}


static boolean isPerfect(int n){
    
    boolean is_it = sumDivisors(n) == n;

    return is_it;

}

void task19(){

    Scanner sca = new Scanner(System.in);

    int n = sca.nextInt();

    IO.print(isPerfect(n));

}

/*“Relatively prime” (aralarında asal): iki sayının 1'den başka ortak 
böleni yoksa aralarında asaldır.

9 ve 7  → ortak bölen sadece 1          → ✅ aralarında asal
12 ve 8 → 2 ve 4 ikisini de böler        → ❌

Write static boolean areRelativelyPrime(int a, int b).
areRelativelyPrime(9, 7) → true · areRelativelyPrime(12, 8) → false */

static boolean areRelativelyPrime(int a, int b){

    for(int i = 2 ; i <= a & i <= b ; i++ ){
        if(a % i == 0 & b % i == 0 ) {
            return false;
        }
    }
    return true;
}

void task20(){
    Scanner sca = new Scanner(System.in);

    int a = sca.nextInt();
    int b = sca.nextInt();

    IO.println(areRelativelyPrime(a,b));


} 


static void doubleAll (int[] arr){
    for(int i = 0 ; i < arr.length ; i++){
        arr[i] = arr[i] * 2;
    }
}

static void printArr (int[] arr){
    for ( int i = 0 ; i < arr.length ; i++ ){
       IO.print(arr[i] + " " ) 
    }
}

void task21 (){
    
    Scanner sca = new Scanner(System.in);

    int no = sca.nextInt();
    int[] arr = new int[no];

    for(int i = 0 ; i < no ; i++ ){
        arr[i] = (int) (Math.random() * 10);
    }
    IO.print("Before: ");
    printArr(arr);
    IO.println(" ");
    doubleAll(arr);
    IO.print("After: ");
    printArr(arr);
}

static int[] positivesOnly(int[] arr){

    int Counter = 0;
    
    for( int i = 0 ; i < arr.length ; i++ ){
        if (arr[i] != 0 & arr[i] > 0){
            Counter++;
        }
    }
    
    int[] result = new int[Counter];
    
    int indexcnt = 0;
    for(int i = 0 ; i > arr.length ; i++){
        if (arr[i] > 0){
            if (indexcnt != Counter){
            result[indexcnt] = arr[i];
            indexcnt++;
            }
        }
    }
    return result;
}

void task22(){
    int[] a = {5, 8, 2};

    for(int b : a){
        IO.println(b);
    }
}


void task23(){
    int[] a = {5, 8, 2, 9};

    int sum = 0;

    for(int b : a){
    sum += b;
    }
    IO.print(sum);
}

void task24(){
    int[] a = {5, 8, 2, 9, 4};
    int much = 0;

    for(int b : a){
        
        if( b % 2 == 0){
            much++;
        }

    }
    IO.print(much);
}

void task25(){
    int[] a = {5, 8, 2, 9, 4};
    int largrst = a[0];

    for(int b : a){
        if(b > largrst){
            largrst = b;
        }
    }

    IO.print(largrst);
}

static void countdonbytwo(int x){
    IO.println(x);

    x -= 2;

    if(x <= 0){
        return;
    }
    
    countdonbytwo(x);
}

static void printascent(int n) {  // n, bu çağrıya verilen sayı.
    if (n == 0) return;           // Sıfıra gelince yazdırmadan dön.
    printascent(n - 1);           // Önce küçük sayıların yazdırılmasını bekle.
    IO.print(n + " ");            // İç çağrı bitince kendi n değerini yazdır.
}

static void tonsum(int n){

    
    tonsum(n - 1);

}

void task26(){


}