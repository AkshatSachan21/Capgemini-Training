public class saddlepoint {
        public static void main(String[] args) {

            int[][] arr = {
                    {3, 7, 8},
                    {9, 11, 13},
                    {15, 16, 17}
            };

            for (int i = 0; i < 3; i++) {

                int min = arr[i][0];
                int col = 0;

                for (int j = 1; j < 3; j++) {

                    if (arr[i][j] < min) {
                        min = arr[i][j];
                        col = j;
                    }
                }

                boolean isMax = true;

                for (int k = 0; k < 3; k++) {

                    if (arr[k][col] > min) {
                        isMax = false;
                        break;
                    }
                }

                if (isMax) {
                    System.out.println("Saddle Point: " + min);
                    System.out.println("Row: " + (i + 1));
                    System.out.println("Col: " + (col + 1));
                }
            }
        }
    }