
public class P05Armstrongnumber {
	// Method to calculate the power of a digit
	private static int power(int base, int exp) {
	int result = 1;
	while (exp != 0) {
	result *= base;
	exp--;
	}
	return result;
	}

	// Method to count the number of digits in a number
	private static int countDigits(int num) {
	int count = 0;
	while (num != 0) {
	count++;
	num /= 10;
	}
	return count;
	}

	// Method to check if a number is an Armstrong number
	public static boolean isArmstrong(int num) {
	int originalNum = num;
	int digits = countDigits(num);
	int sum = 0;

	while (num != 0) {
	int remainder = num % 10;
	sum += power(remainder, digits);
	num /= 10;
	}

	return sum == originalNum;
	}

	public static void main(String[] args) {
	int number = 122; // Example input
	if (isArmstrong(number)) {
	System.out.println(number + " is an Armstrong number.");
	} else {
	System.out.println(number + " is not an Armstrong number.");
	}
	}
	}

