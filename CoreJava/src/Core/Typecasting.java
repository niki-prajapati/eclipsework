
package Core;

public class Typecasting {
	public static void main(String[] args) {
		// 1.implicit(by compiler)
		int i = 4;
		System.out.println(i);
		double d = i;
		System.out.println(d);
		
		// 2.explicit(by user)
		double d1 = 3.4;
		int k = (int) d1;
		System.out.println(k);
		int a = 12, b = 4;
		double c = (double)a / (double)b;
		System.out.println(c);
}
}
