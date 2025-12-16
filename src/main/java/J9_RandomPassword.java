/*
9. Generate a random password with the following rules:
Must be 8 characters long
Must include at least:
One uppercase letter
One lowercase letter
One numeric digit
One special character
✅ Example Output: A9@hjs7K

 */

import java.util.Random;

public class J9_RandomPassword {

        public static void main(String[] args) {
            String password= generateRandomPassword(8);
            System.out.println(password);
        }
        public static String generateRandomPassword(int len) {
            String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghi" +"jklmnopqrstuvwxyz!@#$%&";
            Random rnd = new Random();
            StringBuilder sb = new StringBuilder(len);
            for (int i = 0; i < len; i++)
                sb.append(chars.charAt(rnd.nextInt(chars.length())));
            return sb.toString();
        }
    }


