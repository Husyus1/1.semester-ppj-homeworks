void main(){
	
	double x = 1, y = 9/4;
	boolean b1 = x < y, b2 = y != 2;
	boolean b3 = b1 && b2, b4 = !b1 || !b2;
	boolean b5 = !(!b1 || b2) && (b3 == b4);
	
	
	IO.println(b1);
	IO.println(b2);
	IO.println(b3);
	IO.println(b4);
	IO.println(b5);


}