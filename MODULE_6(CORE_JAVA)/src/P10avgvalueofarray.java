
public class P10avgvalueofarray {
	
	public static void main(String[] args) {
		int[] arr = {10,20,30,40,50,60};
		int var = 0;
		for (int i = 0; i <= arr.length-1 ; i++) {
			//var += arr[i];
			var=var+arr[i];
			System.out.println("print array["+i+"] value = " + arr[i] + " var = " + var);
		}
		
		System.out.println("sum of array= " +var);
		
		int avg;
		avg = var/arr.length;
		
		System.out.println("avg of array= "+avg);
		
	}

}
