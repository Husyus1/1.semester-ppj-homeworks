import java.util.Scanner;
import java.util.Arrays;

void main(){
    Scanner sca = new Scanner(System.in);

    int task_no = sca.nextInt();

    switch (task_no) {
        case 1:
            task1();
            break;
        case 2:
            task2();
            break;
        case 3:
            task3();
            break;
        case 4:
            task4();
            break;
        default:
            IO.print("Enter correvt no");
            break;
    }
    
}

static int power(int b, int e){

    if(e == 0)return 1;

    return b * power(b,e - 1);
}


static int sumDigits(int n){
    if(n < 10) return n;
    
    return n % 10 + sumDigits(n / 10);
}

static int sumFrom(int[] a , int from){
    
    if(from == a.length) return 0;

    return sumFrom(a, 1 + from) + a[from];

}

void task1(){

}

public class Book{

    String title;
    int pages;
    double price;

}

void task2 (){

    Book a = new Book();
    Book b = new Book();
    Book c = new Book();

    a.price = 2.5;
    a.title = "ayar";
    a.pages = 10;
    
    b.price = 3.5;
    b.title = "baba";
    b.pages = 40;

    IO.print( c.price + " " + c.title + " " + c.pages );

}

public class Counter{
    int value;

    void increment(){
        this.value += 1;
    }

    void add(int value){
        this.value += value;
    }

    void reset(){
        this.value *= 0;
    }

    void show(){
        IO.print("Counter: " + this.value);
    }

}

public void task3(){
    Counter a = new Counter();

    a.increment();
    a.increment();
    a.add(10);
    a.add(5);
    a.show();
    a.reset();
    a.show();

}   

void task4(){
    Student mert = new Student();

    mert.setname("mert");

    mert.addpoint(5);
    mert.addpoint(50);
    mert.addpoint(3);

    IO.print(mert.getpoint() + mert.getname());
}

void task5(){
    Pen a = new Pen("red", 10);       // Pen(String,int) → 1 mesaj
    IO.println(a.getcolor() + " " + a.getlength());   // red 10
    IO.println("---");

    Pen b = new Pen("green");         // Pen(String) → this(color, 15) → Pen(String,int)
    IO.println(b.getcolor() + " " + b.getlength());   // green 15  ← 15'i Pen(String) verdi
    IO.println("---");

    Pen c = new Pen();                // Pen() → this("blue") → Pen(String) → this(.., 15) → Pen(String,int)
    IO.println(c.getcolor() + " " + c.getlength());   // blue 15   ← "blue"yu Pen(), 15'i Pen(String) verdi
}