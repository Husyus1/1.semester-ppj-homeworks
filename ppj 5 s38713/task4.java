void main(){

	java.util.Scanner scanner = new java.util.Scanner(System.in);
	int num = scanner.nextInt();
	
	int firstnumber = num % 10;
	int secondnumber = (num - (num % 10)) % 100 / 10 ;
	int thirdnumber = num / 100;
	int finalnumber = firstnumber*100 + secondnumber*10 + thirdnumber;
	
	
	IO.println(finalnumber);
	
	
}