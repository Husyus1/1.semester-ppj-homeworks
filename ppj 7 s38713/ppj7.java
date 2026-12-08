
import java.util.Scanner;

void main(){
	//task1();
	//task2();
	//task3();
	task4();

}

/*void task1(){
	
	
	Scanner scanner = new Scanner(System.in);
	
	
	int a = scanner.nextInt();
	int b = scanner.nextInt();
	int c = scanner.nextInt();
	
	if (a+b+c == 180){

		if(a > 0 && b > 0 && c > 0){
			if (a < 90 && b < 90 && c < 90){
			
			IO.println("Acute-Angled Triangle");
			
			}else {
			
			IO.println("triangle exist");
			}
		}
		else{
		
		IO.println("give positive values");
		
		}
	}
	
	else if(a < 0 && b < 0 && c < 0){
		IO.println("give positive values");
	}
	else {
		
		IO.println("Triangle does not  Exist");
		
	}

}*/

/*void task2(){
	
	Scanner scanner = new Scanner(System.in);
	
	int a = scanner.nextInt();
	int b = scanner.nextInt();
	int c = scanner.nextInt();
	
	if (a > 0 && b > 0 && c > 0){
		if ((a == b && a != c )|| (b == c && b != a) || (a == c && a != b)){
			
			IO.println("YES");
		
		}
		else {
			IO.println("NO");
		}
	}
	
	else {
		IO.println("NO");
		
	}
		
	
}*/

/*void task3() {
    boolean isItRunning = false;
    int hey = isItRunning ? 5 : 8;
    IO.println(hey);
}*/

void task4(){
	Scanner sca = new Scanner(System.in); 

	int a = sca.nextInt();
	int b = sca.nextInt();
	int c = sca.nextInt(); 

	boolean aMiddle = (b <= a && a <= c) || (c <= a && a <= b);
	boolean bmiddle = (c <= b && b <= a) || (a <= b && b <= c);

	int middle = aMiddle ? a : bmiddle ? b : c;
	IO.println(middle);
}