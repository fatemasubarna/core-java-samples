/*
15. A question paper has 15 questions worth either 5 marks or 10 marks.
You need to total exactly 100 marks.
Find the number of 5-mark and 10-mark questions.
✅ Output:
5-mark questions: 10
10-mark questions: 5
 */

public class J15_FindNumber {
    public static void main(String[] args) {

        int totalQuestions = 15;
        int totalMarks = 100;

        int tenMarkQuestions = (totalMarks - (totalQuestions * 5)) / 5;
        int fiveMarkQuestions = totalQuestions - tenMarkQuestions;

        System.out.println("5-mark questions: " + fiveMarkQuestions);
        System.out.println("10-mark questions: " + tenMarkQuestions);
    }

}
