package H1;

public class H1_main {
	static int zone = 3;
	static double price = 100;
	static double Basispreis = 2;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
switch (zone) {
case 1:
	price = Basispreis;
	break;
case 2:
	price = Basispreis + 0.35;
	break;
case 3:
	price = Basispreis + 0.50;
	break;
case 4:
	price = Basispreis + 0.50;
	break;
case 5:
	price = Basispreis + 0.70;
	break;
default:
	price = 4;
	break;
	
}
System.out.println(price);
	}

}
