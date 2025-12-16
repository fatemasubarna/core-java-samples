/*
2. Given an array:
numbers[] = {11, 7, 2, 15, 6}
Calculate the sum of all prime numbers in the array.
✅ Output: 20
 */

public class J2_PrimeNumbers {
    public static void main(String[] args) {

        int numbers[] = {11, 7, 2, 15, 6};
        int sum = 0;

        for (int num : numbers) {
            if (isPrime(num)) {
                sum += num;
            }
        }

        System.out.println("Sum of prime numbers: " + sum);
    }
    // Prime check method
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
