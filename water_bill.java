import java.util.Scanner;
public class water_bill {

    static void calculateBill(double usage) {

        double charge, levy = 0, rebate = 0, total;

        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        }

        if (usage > 60) {
            levy = charge * 0.12;
        }

        total = charge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f | ", charge);

        if (levy > 0) {
            System.out.printf("Levy (12%%): Rs %.2f | ", levy);
        }
        else if (rebate > 0) {
            System.out.printf("Rebate: Rs %.2f | ", rebate);
        }

        System.out.printf("Total: Rs %.2f", total);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage (kL): ");
        double usage = sc.nextDouble();

        calculateBill(usage);

        sc.close();
    }
}