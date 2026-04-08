package Core;
import java.util.Scanner;

public class Arr {
	public static void main(String[] args) {
	System.out.print("Length of array:");
	Scanner sc=new Scanner(System.in);
	int size=sc.nextInt();
	
	int arr[]=new int[size];
	for(int index=0;index<arr.length;index++) {
		System.out.print("enter the elemnt [" +index+ "] =");
		arr[index]=sc.nextInt();
	}
	   int sum=0;
	   for(int index=0;index<arr.length;index++) {
		   sum=sum+ arr[index];
	   }
		
	   System.out.println(+sum);
	
	 System.out.print("search the number");
	 int num=sc.nextInt();
	
	 int counter=0;
	 for(int index=0; index<arr.length;index++)
		 if(num==arr[index]) {
			 System.out.println("yes");
			 counter++;
			 
		 }
		// else
		 //System.out.println("no");
	}
	
	
	
		
}
