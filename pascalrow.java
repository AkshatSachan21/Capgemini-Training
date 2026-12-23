public class pascalrow {
        public static void main(String[] args) {

            int rows = 5;
            int[][] arr = new int[rows][rows];

            for (int i = 0; i < rows; i++) {

                // First element of every row
                arr[i][0] = 1;

                // Last element of every row
                arr[i][i] = 1;

                // Calculate middle elements
                for (int j = 1; j < i; j++) {
                    arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
                }
            }

            // Print Pascal's triangle
            for (int i = 0; i < rows; i++) {

                for (int j = 0; j <= i; j++) {
                    System.out.print(arr[i][j] + " ");
                }

                System.out.println();
            }
        }
    }