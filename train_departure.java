public class train_departure {
        static void calculateArrival(int hour, int minute, int duration) {

            // Convert departure time into total minutes
            int totalMinutes = (hour * 60) + minute + duration;

            // Calculate days ahead
            int days = totalMinutes / 1440;

            // Remaining minutes after removing full days
            int remaining = totalMinutes % 1440;

            // Convert remaining minutes into hours and minutes
            int arrivalHour = remaining / 60;
            int arrivalMinute = remaining % 60;

            System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                    arrivalHour, arrivalMinute, days);
        }

        public static void main(String[] args) {

            int hour = 22;
            int minute = 45;
            int duration = 195;

            calculateArrival(hour, minute, duration);
        }
    }
