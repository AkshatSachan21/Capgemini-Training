import java.util.*;
public class hotel_charges {

        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

           char room = 'D';
            int nights = 3;
            boolean peakSeason = true;
            boolean weekend = true;
            boolean breakfast = true;

            double baseRate = 0;

            if (room == 'S') {
                baseRate = 2500;
            } else if (room == 'D') {
                baseRate = 4000;
            } else if (room == 'U') {
                baseRate = 7000;
            }

            if (peakSeason) {
                baseRate = baseRate + (baseRate * 0.25);
            }

            if (weekend) {
                baseRate = baseRate + 500;
            }

            if (breakfast) {
                baseRate = baseRate + 350;
            }

            double total = baseRate * nights;
            System.out.printf("Nightly Rate : Rs %.2f\n", baseRate);
            System.out.printf("%d-Night Total: Rs %.2f\n", nights, total);
        }
    }


}
