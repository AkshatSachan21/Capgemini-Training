import java.util.Scanner;

public class thermostat {

    static void checkThermostat(char season, int temp) {
        String mode;

        switch (Character.toUpperCase(season)) {

            case 'S':
                if (temp > 28) {
                    mode = "High Cool";
                } else if (temp >= 23) {
                    mode = "Eco Cool";
                } else {
                    mode = "Fan Only";
                }

                System.out.println("Season: Summer | Temp: " + temp +
                        " C -> Mode: " + mode);
                break;

            case 'W':
                if (temp < 16) {
                    mode = "High Heat";
                } else if (temp <= 22) {
                    mode = "Eco Heat";
                } else {
                    mode = "Fan Only";
                }

                System.out.println("Season: Winter | Temp: " + temp +
                        " C -> Mode: " + mode);
                break;

            default:
                System.out.println("Invalid Season");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Temperature: ");
        int temp = sc.nextInt();

        checkThermostat(season, temp);

        sc.close();
    }
}