
package Core;
import java.util.Scanner;
public class array2 {
	public static void main(String[] args) 
	{
		int[][] a=new int[3][3];
		for(int i=0;i<3;i++) 	//use for row
		{
			for(int j=0;j<3;j++)   //use for column
			{
				a[i][j]=j;
				System.out.print(a[i][j]+ "");
			}
			System.out.println();
		}
		
				
		
		
		Scanner sc=new Scanner(System.in);
		
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<3;j++) 
			{
				System.out.print("enter value : ");
				a[i][j]=sc.nextInt();
			}
			System.out.println();
		}
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<3;j++) 
			{
				System.out.print(a[i][j]+ " ");
			
			}
			System.out.println();
		}
	}

}
