// Question 8: Area of a triangle can be calculated if lengths of its three sides is known by using the Heron's formula which says that Square root of (s(s-a)(s-b)(s-c)) where s is half of the perimeter of the triangle that can be calculated by adding length of all the three sides and then dividing it by 2.

import java.util.Scanner;
public class QuestionNo08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side a: ");
        double a = sc.nextDouble();
        System.out.print("Enter side b: ");
        double b = sc.nextDouble();
        System.out.print("Enter side c: ");
        double c = sc.nextDouble();
        if (a + b > c && a + c > b && b + c > a) {
            double s = (a + b + c) / 2;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("Area of Triangle = " + area);
        } else {
            System.out.println("These sides do not form a triangle");
        }
    }
}
