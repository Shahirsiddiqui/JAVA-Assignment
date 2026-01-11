// Question1: Write a program that prints the percentage marks of high school graduates by taking input of sum of their obtained marks and Maximum marks.

import java.util.Scanner;
public class QuestionNo01 {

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
