/*
7. Input string: "abcaabbcc"
Print all unique characters and their total count.
✅ Output:
Unique characters: a, b, c
Total unique characters: 3
 */
import java.util.HashSet;

public class J7_UniqueCharacters {

        public static void main(String[] args) {

            String input = "abcaabbcc";
            HashSet<Character> hashSet = new HashSet();
            for (char c : input.toCharArray()) {
                hashSet.add(c);
            }

            System.out.print("Unique characters: ");
            //System.out.print("Unique characters: "+ "c.length");


            int i = 0;
            for (char c : hashSet) {
                i++;
                if (i < hashSet.size()) {
                    System.out.print(c + ", ");
                } else {
                    System.out.print(c);
                }
            }
            System.out.println("\nTotal unique characters: " + hashSet.size());
        }
    }
