/*
Remove all vowels from a string.

Input: "I am a SQA Engineer"

        ✅ Output: m sq ngnr

 */
import java.util.HashSet;
public class J11_RemoveVowel {
    public static void main(String[] args) {
        String input = "I am a SQA Engineer";
        String result = input.replaceAll("[aeiouAEIOU]", "").trim();
        System.out.println(result);


    }
}
