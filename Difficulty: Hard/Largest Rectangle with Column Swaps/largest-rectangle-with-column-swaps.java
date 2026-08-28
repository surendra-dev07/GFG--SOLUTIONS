

import java.util.Arrays;

public class Solution {
    public static int maxArea(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        int[] height = new int[m];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            // Update consecutive heights for the current row
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 1) {
                    height[j]++;
                } else {
                    height[j] = 0;
                }
            }

            // Create a copy to sort without altering column alignment tracking
            int[] sortedHeights = height.clone();
            Arrays.sort(sortedHeights);

            // Calculate max area (scanning backwards since Arrays.sort sorts in ascending order)
            for (int j = m - 1; j >= 0; j--) {
                int width = m - j;
                int area = sortedHeights[j] * width;
                if (area > maxArea) {
                    maxArea = area;
                }
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int[][] mat = {
            {0, 1, 0, 1, 0},
            {0, 1, 0, 1, 1},
            {1, 1, 0, 1, 0}
        };

        System.out.println("Maximum Area = " + maxArea(mat));
    }
}





















































































































