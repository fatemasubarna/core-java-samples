/*
4. Find the missing number in the array:
numbers[] = {0, 1, 2, 4, 5}
Use the formula: n(n+1)/2 - sum(array)
✅ Output:3
 */

public class J4_MissingNumber {
    public static void main(String[] args) {
        int numbers [] = {0, 1, 2, 4, 5};
        int n = numbers.length;
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        int missing = n * (n + 1) / 2 - sum;

        System.out.println("Missing number: " + missing);

    }

}
