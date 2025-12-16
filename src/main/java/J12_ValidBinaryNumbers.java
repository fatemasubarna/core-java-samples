/*
Check if a given string is a valid binary number (only contains 0 and 1).

Example 1: "1001" → ✅ true
Example 2: "2001" → ❌ false
 */
public class J12_ValidBinaryNumbers {
    public static boolean isBinary(String str) {
        return str.matches("[01]+");
    }
    public static void main(String[] args) {
        String input1 = "1001";
        String input2 = "2001";

        System.out.println(isBinary(input1));
        System.out.println(isBinary(input2));
    }
}
