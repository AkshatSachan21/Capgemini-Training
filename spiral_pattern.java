public class spiral_pattern {
    public static void main (String [] args){
        int arr [][] = {{1,2,3},
        {4,5,6},
        {7,8,9} };


        int top = 0, bottom = 2;
        int left = 0, right = 2;

        while(top>= bottom && left>= right){

            for (int i = left; i <= right; i++) {
                System.out.print(arr[top][i] + " ");
            }
            top++;

            // 2. Traverse right column (top to bottom)
            for (int i = top; i <= bottom; i++) {
                System.out.print(arr[i][right] + " ");
            }
            right--;

            // 3. Traverse bottom row (right to left)
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(arr[bottom][i] + " ");
                }
                bottom--;
            }

            // 4. Traverse left column (bottom to top)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }

        System.out.println("\b]");
        }
    }
