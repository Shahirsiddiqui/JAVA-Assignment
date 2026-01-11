// Question 6: A quadrilateral with at least one pair of parallel sides is called a trapezoid or trapezium. The area K of a trapezoid is given by K = h * (a + b)/2, where a and b are the lengths of the parallel sides, h is the height (the perpendicular distance between these sides). Write a program that takes input lengths of two parallel sides and the perpendicular distance between these two parallel lines, and prints the area of this trapezoid.

import java.util.Scanner;
public class QuestionNo06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of first parallel side (a): ");
        double a = sc.nextDouble();
        System.out.print("Enter length of second parallel side (b): ");
        double b = sc.nextDouble();
        System.out.print("Enter height (h): ");
        double h = sc.nextDouble();
        double area = h * (a + b) / 2;
        System.out.println("Area of the trapezoid = " + area);
    }
}

