// Question4: Write a program to calculate and print the original selling price if the discounted selling price and discount percentage is entered by the user.

import java.util.Scanner;
public class QuestionNo04{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter discounted selling price: ");
        double discountedPrice = sc.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discountPercentage = sc.nextDouble();
        double originalPrice = discountedPrice / (1 - (discountPercentage / 100));
        System.out.println("Original Selling Price = " + originalPrice);
    }
}