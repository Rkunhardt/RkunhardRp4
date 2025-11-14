package H2;
public class H2_main {
	static boolean a = true;
	static boolean b = true;
	static boolean c = true;
	static boolean x = true;
	static boolean y = true;
	static int input = 10;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
if (input == 10 || input ==  11) {
x = true;}
else{x = false;
}
if (input == 1 || input ==  11) {
y = true;}
else{y = false;
}
if (x == true && y == true ) {
	a = true;
}else {
	a = false;
}
if (x == true || x != y) {
	b = true;
}else {
	b = false;
}
if (y == false) {
	c = true;
}else {
	c = false;
}
System.out.println("x ist" + x);
System.out.println("y ist" + y);
System.out.println("a ist" + a);
System.out.println("b ist" + b);
System.out.println("c ist" + c);
}

	}


