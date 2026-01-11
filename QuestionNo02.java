// Question2: Write a program that takes input of radius of circle and prints its circumference and area.

import java.util.Scanner;
public class QuestionNo02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of the circle: ");
        double radius = sc.nextDouble();
        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        System.out.println("Circumference = " + circumference);
        System.out.println("Area = " + area);
    }
}
