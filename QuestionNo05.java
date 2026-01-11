// Question 5: Watts is the measure of power consumption of electrical appliances. Which can be calculated by using voltmeter and ammeter to read the voltage and ampere. Write a program that prints the Watts against the user given volt and ampere reading.

import java.util.Scanner;
public class QuestionNo05 {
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
