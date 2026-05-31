package module3;

import java.util.Scanner;

public class GroceryBillCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter coupon amount: ");
        double coupon = input.nextDouble();

        if (coupon <= 0 || coupon > 1) {
            coupon = 0.10;
        }

        System.out.print("Enter Week 1 grocery bill: ");
        double week1 = input.nextDouble();

        System.out.print("Enter Week 2 grocery bill: ");
        double week2 = input.nextDouble();

        System.out.print("Enter Week 3 grocery bill: ");
        double week3 = input.nextDouble();

        System.out.print("Enter Week 4 grocery bill: ");
        double week4 = input.nextDouble();

        double monthlyTotal = week1 + week2 + week3 + week4;
        double weeklyAverage = monthlyTotal / 4;

        double monthlyTotalCoupon = monthlyTotal * (1 - coupon);
        double weeklyAverageCoupon = monthlyTotalCoupon / 4;

        System.out.println("Monthly Total: $" + monthlyTotal);
        System.out.println("Weekly Average: $" + weeklyAverage);

        System.out.println("Monthly Total with Coupon: $" + monthlyTotalCoupon);
        System.out.println("Weekly Average with Coupon: $" + weeklyAverageCoupon);

        input.close();
    }
}