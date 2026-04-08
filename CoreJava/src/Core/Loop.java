
package Core;

public class Loop {
public static void main(String[] args) {
	for(int i=1;i<=10;i++) {
		System.out.println("for increment=" +i);
	}
	for(int i=10;i>=1;i--) {
		System.out.println("for decrement="+i);
	}
	
	//while loop
	int i=1;
	while(i<=10) {
		System.out.println("while increment="+i);
		i++;
	}
	
	int j=10;
	while(j>=1) {
		System.out.println("while decrement="+j);
		j--;
	}
	
	//do while loop
	int A=1;
	do {
		System.out.println("do while increment="+A);
		A++;
		
	}while(A<=10);
	
	int B=10;
	do {
		System.out.println("do while decrement="+B);
		B--;
		
	}while(B>=1);
	
	
	
	
	
	
	
}
}




