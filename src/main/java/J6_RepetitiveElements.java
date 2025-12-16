/*
6. Given an array:

numbers[] = {1, 2, 3, 4, 4, 5, 6, 6, 7}

Return only the repetitive elements.

✅ Output:4, 6
 */



public class J6_RepetitiveElements {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 4, 5, 6, 6, 7};

        for(int i=0;i< numbers.length;i++){
            for(int j=i+1;j< numbers.length;j++){
                if(numbers[i]==numbers[j]){
                    System.out.println(numbers[i]);
                }
            }
        }
    }
}
