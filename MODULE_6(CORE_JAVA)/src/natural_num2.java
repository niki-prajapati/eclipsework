
public class natural_num2 {
    public static void main(String[] args) {
        int count = 1; // Natural numbers start from 1
        int limit = 10; // We want the first 10 numbers

        System.out.println("The first 10 natural numbers are:");

        // While loop to print numbers from 1 to 10
        while (count <= limit) {
            System.out.println(count + " ");
            count++; // Increment count to avoid infinite loop
        }

        System.out.println(); // Move to the next line after printing
    }

}
