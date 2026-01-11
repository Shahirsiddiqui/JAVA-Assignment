Question 1: Write a program that prints the percentage marks of high school graduates by taking input of sum of their obtained marks and Maximum marks.

import java.util.Scanner;
public class Assignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter obtained marks: ");
        double obtained = sc.nextDouble();
        System.out.print("Enter total marks: ");
        double total = sc.nextDouble();
        double percentage = (obtained / total) * 100;
        System.out.println("Percentage = " + percentage + "%");
    }
}

Question 2: Write a program that takes input of radius of circle and prints its circumference and area.

import java.util.Scanner;
public class Assignment {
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

Question 3: Discounted Selling price is to be calculated if original selling price and discount percentage is given. Write a program to calculate and print discounted selling price of the user given two inputs (1) original selling price and (2) discounted selling price.

import java.util.Scanner;
public class Assignment {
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

Question 4: Write a program to calculate and print the original selling price if the discounted selling price and discount percentage is entered by the user.

import java.util.Scanner;
public class Assignment {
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

Question 5: Watts is the measure of power consumption of electrical appliances. Which can be calculated by using voltmeter and ammeter to read the voltage and ampere. Write a program that prints the Watts against the user given volt and ampere reading.

import java.util.Scanner;
public class Assignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter voltage (in volts): ");
        double voltage = sc.nextDouble();
        System.out.print("Enter current (in amperes): ");
        double current = sc.nextDouble();
        double watts = voltage * current;
        System.out.println("Power Consumption = " + watts + " Watts");
    }
}

Question 6: A quadrilateral with at least one pair of parallel sides is called a trapezoid or trapezium. The area K of a trapezoid is given by K = h * (a + b)/2, where a and b are the lengths of the parallel sides, h is the height (the perpendicular distance between these sides). Write a program that takes input lengths of two parallel sides and the perpendicular distance between these two parallel lines, and prints the area of this trapezoid.

import java.util.Scanner;
public class Assignment {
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

Question 7: An even number is an integer of the form n=2k, where k is an integer. The even numbers are therefore ..., -4, -2, 0, 2, 4, 6, 8, 10,... of the form n=2k+1, where k is an integer. The odd numbers are therefore ..., -3, -1, 1, 3, 5, 7,... so for the purpose of writing a computer program we can deduce that if, upon dividing a real integer number by 2 leaves one as remainder then that number will be called an odd number otherwise it is an even number. Write a program that takes input an integer number and prints “EVEN” if it is an even number and if it is an odd number than it prints “ODD”.

import java.util.Scanner;
public class Assignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer number: ");
        int number = sc.nextInt();
        if (number % 2 == 0) {
            System.out.println("EVEN");
        } else {
            System.out.println("ODD");
        }
    }
}

Question 8: Area of a triangle can be calculated if lengths of its three sides is known by using the Heron's formula which says that Square root of (s(s-a)(s-b)(s-c)) where s is half of the perimeter of the triangle that can be calculated by adding length of all the three sides and then dividing it by 2.

import java.util.Scanner;
public class Assignment {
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

