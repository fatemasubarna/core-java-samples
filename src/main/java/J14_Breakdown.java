
/*
14. Write a program to break down a given amount into currency notes.

Available notes: [1000, 500, 200, 100, 50, 20, 10, 5, 2, 1]

Input: 546

✅ Output:

500 x 1
20 x 2
5 x 1
1 x 1

 */
public class J14_Breakdown {
    public static void main(String[] args) {

        int amount = 546;

        int[] notes = {1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int note : notes) {
            if (amount >= note) {
                int count = amount / note;
                amount = amount % note;
                System.out.println(note + " x " + count);
            }
        }
    }
}
