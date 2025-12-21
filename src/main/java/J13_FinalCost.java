/*
13. Given a paragraph:

A Core i7 laptop price is 85000 tk and a gaming mouse price is 2500 tk. If I buy the laptop and 1 piece of mouse, what will be my total cost after giving 15% discount?
Extract the digits and calculate the final cost after the discount.

✅ Output: 74,375 tk

 */
public class J13_FinalCost {
    public static void main(String[] args) {
        int laptopPrice = 85000;
        int mousePrice = 2500;
        double discountRate = 0.15; // 15% discount


        int totalBeforeDiscount = laptopPrice + mousePrice;


        double discountAmount = totalBeforeDiscount * discountRate;


        double finalCost = totalBeforeDiscount - discountAmount;
        System.out.println("Final cost after discount: " + finalCost + " tk");

        // Format output with comma separator
        System.out.println("\n✅ Output: " + String.format("%,d", (int)finalCost) + " tk");
    }


}
