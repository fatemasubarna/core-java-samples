/*
5. Given an array with repeating elements:
numbers[] = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4}
Count the occurrence of each number.
✅ Output:
1: 1
2: 2
3: 3
4: 4
 */

public class J5_Count_Occurrence {
        public static void main(String[] args) {
            int[] numbers = {1, 2, 2, 3, 3, 3, 4, 4, 4, 4};

            boolean[] visited = new boolean[numbers.length];

            for (int i = 0; i < numbers.length; i++) {

                if (visited[i]) continue; // Skip if already counted

                int count = 1;

                for (int j = i + 1; j < numbers.length; j++) {
                    if (numbers[i] == numbers[j]) {
                        count++;
                        visited[j] = true; // Mark duplicate as visited
                    }
                }

                System.out.println(numbers[i] + " appears " + count + " times");
            }
        }
    }

