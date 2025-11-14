package H3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
float celsiusFloat = (float)14.2;
float fahrenheitFloat = 0;
double celsiusDouble = 14.2;
double fahrenheitDouble = 0;

fahrenheitFloat = (celsiusFloat * 9f / 5f + 32f);
fahrenheitDouble = (celsiusDouble *9 / 5 + 32);


System.out.println("FLoat:" + fahrenheitFloat);
System.out.println("Double:" + fahrenheitDouble);
}
}