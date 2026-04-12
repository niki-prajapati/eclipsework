
public class P11arrayIndex {
	
	public static void main(String[] args) {
		int[] arr = {10,20,30,40,50,60};
		int var = 0;
		for (int i = 0; i <= arr.length-1 ; i++) {
			var=var+arr[i];
			System.out.println("print index of an array["+i+"] having value = " + arr[i]);
		}	
	}

}
