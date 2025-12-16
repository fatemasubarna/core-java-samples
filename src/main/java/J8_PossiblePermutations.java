/*
8. Input string: "cat"
Print all possible permutations of the string and count them.
 ✅ Output:
Permutations: cat, cta, act, atc, tac, tca
Total permutations: 6
  */
public class J8_PossiblePermutations {

        static int count = 0;

        public static void main(String[] args) {
            String input = "cat";
            System.out.print("Permutations: ");
            permute("", input);
            System.out.println("\nTotal permutations: " + count);
        }

        static void permute(String prefix, String remaining) {
            if (remaining.length() == 0) {
                System.out.print(prefix + " ");
                count++;
                return;
            }

            for (int i = 0; i < remaining.length(); i++) {
                permute(
                        prefix + remaining.charAt(i),
                        remaining.substring(0, i) + remaining.substring(i + 1)
                );
            }
        }
    }
