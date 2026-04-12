
public class P13compareString {

		   public static void main(String[] args) {
		       String str1 = "java";
		       String str2 = "python";
		       String str3 = "testing";
		       String str4 = "testing";
		       String str5 = "java";
		       System.out.println("Comparing " + str1 + " and " + str2 + " : " + str1.equals(str2)); // false
		       System.out.println("Comparing " + str3 + " and " + str4 + " : " + str3.equals(str4)); // true
		       System.out.println("Comparing " + str4 + " and " + str5 + " : " + str4.equals(str5)); // false
		   }
		}



