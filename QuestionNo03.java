// Question3: Discounted Selling price is to be calculated if original selling price and discount percentage is given. Write a program to calculate and print discounted selling price of the user given two inputs (1) original selling price and (2) discounted selling price.

import java.util.Scanner;
public class QuestionNo03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter original selling price: ");
        double originalPrice = sc.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discountPercentage = sc.nextDouble();
        double discountAmount = (discountPercentage / 100) * originalPrice;
        double discountedPrice = originalPrice - discountAmount;
        System.out.println("Discounted Selling Price = " + discountedPrice);
    }
}
