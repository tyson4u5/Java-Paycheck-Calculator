import java.util.Scanner;

public class WeeklyPayCalculator {

    public static void main(String[] args) {

        // Create a Scanner so the user can enter information.
        Scanner input = new Scanner(System.in);

        // Display the program title.
        System.out.println("=== Weekly Pay Calculator ===");

        // Ask the user for their hourly pay rate.
        System.out.print("Enter your hourly pay rate: $");
        double hourlyRate = input.nextDouble();

        // Ask the user how many hours they worked during the week.
        System.out.print("Enter the number of hours worked this week: ");
        double hoursWorked = input.nextDouble();

        // Variables used to store the calculated pay amounts.
        double regularPay;
        double overtimePay = 0;
        double totalPay;

        // Employees receive their normal hourly rate for the first 40 hours.
        // Any hours over 40 are calculated at 1.5 times the hourly rate.
        if (hoursWorked > 40) {
            double overtimeHours = hoursWorked - 40;
            regularPay = 40 * hourlyRate;
            overtimePay = overtimeHours * hourlyRate * 1.5;
            totalPay = regularPay + overtimePay;
        } else {
            regularPay = hoursWorked * hourlyRate;
            totalPay = regularPay;
        }

        // Display the results for the user.
        System.out.println();
        System.out.println("=== Pay Summary ===");
        System.out.printf("Hourly Rate: $%.2f%n", hourlyRate);
        System.out.printf("Hours Worked: %.2f%n", hoursWorked);
        System.out.printf("Regular Pay: $%.2f%n", regularPay);
        System.out.printf("Overtime Pay: $%.2f%n", overtimePay);
        System.out.printf("Total Weekly Pay: $%.2f%n", totalPay);

        // Close the Scanner when the program is finished.
        input.close();
    }
