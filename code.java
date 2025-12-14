import java.util.*;
public class code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        int nums[][][] = new int[n][m][k];

        // filling with random values
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int p = 0; p < k; p++) {
                    nums[i][j][p] = (int)(Math.random() * 10);
                }
            }
        }

        // printing the 3D array
        for (int[][] twoD : nums) {
            for (int[] oneD : twoD) {
                for (int value : oneD) {
                    System.out.print(value + " ");
                }
                System.out.println();
            }
            System.out.println(); // layer separation
        }
    }
}


    
