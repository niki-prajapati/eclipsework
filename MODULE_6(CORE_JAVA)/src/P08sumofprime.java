
public class P08sumofprime {
	 // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false; // 0, 1, and negatives are not prime
        if (num == 2) return true;  // 2 is prime
        if (num % 2 == 0) return false; // Even numbers > 2 are not prime

        // Check divisibility up to sqrt(num)
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int count = 0;       // Number of primes found
        int number = 2;      // Current number to check
        long sum = 0;        // Sum of primes (long to avoid overflow)

        // Loop until we find 100 prime numbers
        while (count < 100) {
            if (isPrime(number)) {
                sum += number;
                count++;
            }
            number++;
        }

        // Output the result
        System.out.println("Sum of the first 100 prime numbers is: " + sum);
    }
}

