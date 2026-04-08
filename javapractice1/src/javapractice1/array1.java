package javapractice1;
import java.util.Scanner;

public class array1 {
	public static void main(String[] args) 
	{
		int[] a=new int[5];
		//for(int i=0;i<5;i++)
		//{
			//a[i]=i;
			//System.out.println(a[i]);
		//}
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the size of array");
		int num=sc.nextInt();
		for(int i=0;i<num;i++) 
		{
			System.out.print("enter value " );
			a[i]=sc.nextInt();
		}
		for(int i=0;i<num;i++) 
		{
			System.out.println(a[i]);
		}
		
	}

}
