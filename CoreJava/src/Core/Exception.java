package Core;



import java.util.InputMismatchException;
import java.util.Scanner;

class XYZ{
	public void division() throws ArithmeticException,InputMismatchException
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a= ");
		int a=sc.nextInt();
		System.out.println("Enter b= ");
		int b=sc.nextInt();
		int c= a/b;
		System.out.println("c= " +c);
	}
	public void passnum(int num) {
		if(num>0) {
			System.out.println("num = "+num);
		}else {
			throw new ArithmeticException("number is less than 0");
		}
	}
}

public class Exception {
			public static void main(String[] args) {
				XYZ x=new XYZ();
				x.passnum(10);
				try {
					x.division();
				}
				catch(ArithmeticException e) {
					System.out.println("");
				}
				
				
					
				}
				
	
}

