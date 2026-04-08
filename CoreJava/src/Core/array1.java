package Core;
import java.util.Scanner;

public class array1 {
	public static void main(String[] args) {
		int[] a=new int[5];   //initialization of an array ; 0-4
		//for(int i=0;i<5;i++)
		//{
		//	a[i]=i;
		//	System.out.println(a[i]);
		//}
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("How many elements you want store in array (0-5)");
		int no=sc.nextInt();
		
		for(int i=0;i<no;i++)
		{
			System.out.println("enter value");
			a[i]=sc.nextInt();
		}
		for(int i=0;i<no;i++)
		{
			System.out.println(a[i]);
		}	
	}
}
