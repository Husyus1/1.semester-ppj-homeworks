void main(){
	//task3();
	//task4();
	//task5();
	//task6();
	//task7();
	//task9();
	task10();
}

/*void task3(){
	int n = -1;
	int k = n & 0xFF;
	//sonunun ayni olmasi icin 11111111 koydunh ve and yazmam birebir ayni olmasini saglayacakti oyuzdenc
	IO.println(k);
	
	
}*/

/*void task4(){
	int n = 1793; // variable n set
	int k = n >> 8 & 0xFF; //i made variable n's bits move 8 times right so that made 1 byte movement than i made k idenical with n's new version b adding and operation
	IO.println(k);
	
	
}*/

/*void task5(){
	
	int n = 70;
	int k = n ^ 32; //I changed 5th bit of n
	
	System.out.println((char) n + " " + (char) k);//this code shows the result but it changes my integer numbers to char so thats how it shows 2 diffrent number
}*/

/*void task6(){
	//m and n must be smaller than 256
	
	
	int n = 3;
	int m = 15;
	int kfbyte = m & 0xFF;
	int ksbyte = n << 8; 
	int k = kfbyte | ksbyte;
	
	IO.println(k);
	
	
}*/

/*void task7(){
	int n = 65025;
	int k = n ^ 0b1111111100000000;

	
	IO.println(k);
	
	
	
}*/

/*void task9(){
	int x = 13;
	int n1 = x & 0b1000;
	int n2 = x & 0b0100;
	int n3 = x & 0b0010;
	int n4 = x & 0b0001;
	
	IO.println(n4+" "+n3+" "+n2+" "+n1);
}*/

void task10(){
	int color = 370208;
	int s1green = color & 0b1111111100000000;
	int green = s1green >> 8;
	
	IO.println(green);
	
}
