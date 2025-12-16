/*
3. Given an array with duplicates:
numbers[] = {11, 7, 7, 11, 2, 15, 6, 6}
Remove all duplicate values and then calculate the sum of the unique elements.
✅ Output:41
 */


import java.util.HashSet;

public class J3_Sum_UniqueElements {
    public static void main(String[] args) {
        int[] numbers = {11, 7, 7, 11, 2, 15, 6, 6};
        HashSet<Integer> unique = new HashSet();
        for (int num : numbers) {
            unique.add(num);
        }
        int sum = 0;
        for (int num : unique) {
            sum += num;
        }

        System.out.println(sum);
    }
}
