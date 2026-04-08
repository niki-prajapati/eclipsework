import java.util.Scanner;




public class greatest_number1 {
public static void main(String[] args) {
	
	System.out.println("Enter Three Numbers");
	
	int arr[]=new int[3];
	for(int i=0;i<arr.length;i++) {
		Scanner sc=new Scanner(System.in);
			arr[i]=sc.nextInt();
	}
	int max = arr[0];
	for(int index=1; index<arr.length;index++) {
		if (arr[index] > max) {
			max= arr[index];
		} 
	}
	System.out.println("maximum number is = " +max);
}
}
