package Core;

import java.util.Scanner;

public class Array {
	public static void main(String[] args) {
		int array1[]= {1,2,3};
		{
			for(int i=0;i<3;i++) {
				System.out.println(array1[i]);
				
			}
			System.out.println("Enter the size of Array:");
			Scanner sc= new Scanner(System.in);
			int size = sc.nextInt();
			
			int arr[] = new int[size];
			
			for(int index =0;index< arr.length; index++) {
				System.out.print("enter the element[" +index+ "] :");
				arr[index]= sc.nextInt();
			}
			System.out.println("Final array:");
			for(int index=0; index < arr.length; index++) {
				System.out.println(arr[index]);
			
			}
			
			int sum = 0;
			for(int index = 0; index< arr.length; index++) {
				sum = sum + arr[index];
			}
			System.out.println("sum :" +sum);
			
			System.out.println("enter number to search in array :");
			int num= sc.nextInt();
			
			int counter = 0;
			for(int index=0;index< arr.length;index++) {
				if(num== arr[index]) {
					counter++;
				}
			}
			if (counter>0) {
				System.out.println("yes "+counter+" times");
			}else {
				System.out.println("not");
			}
			
			int max = arr[0];
			for(int index=1; index<arr.length;index++) {
				if (arr[index] > max) {
					max= arr[index];
				} 
			}
			System.out.println("max = " +max);
			
			int min = arr[0];
			for(int index=1; index<arr.length;index++) {
				if (arr[index] <min) {
					min= arr[index];
				} 
			}
			System.out.println("min = " +min);
			
			
		}
	
	}
}
