
import java.util.Scanner;

void main(){
    Scanner scanner = new Scanner(System.in);
    
    IO.print("Enter the task number: ");
    int task_no = scanner.nextInt();

    switch(task_no){

    case 1 -> task1();
    case 2 -> task2();
    case 3 -> task3();
    case 4 -> task4();
    case 5 -> task5();
    case 6 -> task6();
    case 7 -> task7();
    default -> IO.println("Enter Right Task Number");
    }
}


void task1(){

    Scanner scanner = new Scanner(System.in);

    int a = scanner.nextInt();
    int b = scanner.nextInt();

    if(b < a){
        int tmp = a;
        a = b;
        b = tmp; 
    }

    int sum = 0;
    for (int i = a ;i <= b ; i++){
        sum = sum + i;

    }

    IO.println(sum); 
}

void task2(){
    Scanner scanner = new Scanner(System.in);    

    int a = scanner.nextInt();
    int b = scanner.nextInt();

    if(b < a){
        int tmp = a;
        b = a;
        b = tmp ;
    }
    
    int number = 0;
    for (number = a;number < b; number++){
        if(number % 3 == 0){
            IO.print(number+", ");
        }
        else if(number % 5 == 0){
            IO.print(number+", ");
        }


    }


}

void task3(){
    Scanner scanner = new Scanner(System.in);
    

}

void task4(){
    int sum = 0;
    int roll1 = 0;
    int roll2 = 0;
    do{
        roll1 = (int)(Math.random() * 6) + 1;
        roll2 = (int)(Math.random() * 6) + 1;  
        sum = roll1 + roll2;
        IO.print(sum + " ");
    }
    while ( sum != 9 );
}

void task5(){
    Scanner scanner = new Scanner(System.in);
    int stopper = 1;
    int number = 0;
    int max = Integer.MIN_VALUE;
    int min = Integer.MAX_VALUE;
    
    do{
        IO.print("Enter number or enter zero to stop:");
        int nno = scanner.nextInt();
            
        if (nno == 0){
            min = nno;
            stopper = 0;
        
        }
        else {
            if(max < nno){
                
                max = nno;
            
            }

            else if(min > nno){
            
                min = nno;
            
            }
        }

    }
    while( stopper != 0 );

    IO.println(" ");
    IO.println("Biggest number you have entered is=" + max);
    IO.println("Smallest number that you have entered is=" + min);
}

/*Read n with Scanner and print an n × n square of #.

Example for n = 4:

####
####
####
#### */
void task6(){
Scanner scanner = new Scanner(System.in);

int n = scanner.nextInt();

for(int i = 0 ; i < n ; i++ ){
    for(int l = 0 ; l < n ; l++ ){
        IO.print("#");
    }
    IO.println();
}


} 

void task7(){
    Scanner sca = new Scanner(System.in);
    
    int n = sca.nextInt();

    for(int i = 1 ; i <= n ; i++ ){
        for(int l = 0 ; l < i ; l++ ){
                IO.print("*");
        }
        IO.println();
}
}