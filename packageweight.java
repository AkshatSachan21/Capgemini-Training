public class packageweight {

        public static void main(String[] args) {

            char zone = 'E';

            double weight = 60;

            boolean hazardous = true;

            boolean priority = true;

            double rate = 0;

            if (zone == 'N') {
                rate = 12;
            }
            else if (zone == 'S') {
                rate = 15;
            }
            else if (zone == 'E') {
                rate = 18;
            }
            else if (zone == 'W') {
                rate = 14;
            }

            double baseCharge = weight * rate;

            double heavyFee = 0; //

            if (weight > 50) {
                heavyFee = baseCharge * 0.10;
            }

            double hazardFee = 0;

            if (hazardous == true) {
                hazardFee = 500;
            }

            double total = baseCharge + heavyFee + hazardFee;

            if (priority == true) {
                total = total * 1.25;
            }

            System.out.printf("Zone Base Charge  : Rs %.2f\n", baseCharge);

            System.out.printf("Heavy Fee (10%%)   : Rs %.2f\n", heavyFee);

            System.out.printf("Hazard Escort Fee : Rs %.2f\n", hazardFee);

            System.out.printf("Priority Total    : Rs %.2f\n", total);

        }
    }


