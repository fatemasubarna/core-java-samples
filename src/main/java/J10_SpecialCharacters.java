/*
10. Remove all special characters from a string.

Input: "s@atur!day"

✅ Output: saturday
 */
public class J10_SpecialCharacters {
        public static void main(String[] args) {

            String input = "s@atur!day";

            // Keep only letters (a–z, A–Z)
            String output = input.replaceAll("[^a-zA-Z]", "");

            System.out.println(output);
        }



}
