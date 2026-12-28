package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_6_Advance_DSA_4_TwoDimensional;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Unique Paths in a Grid
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a grid of size n * m, lets assume you are starting at (1,1) and your goal is to reach (n, m).
At any instance, if you are on (x, y), you can either go to (x, y + 1) or (x + 1, y).

Now consider if some obstacles are added to the grids.
Return the total number unique paths from (1, 1) to (n, m).

Note:
1. An obstacle is marked as 1 and empty space is marked 0 respectively in the grid.
2. Given Source Point and Destination points are 1-based index.



Problem Constraints

1 <= n, m <= 100
A[i][j] = 0 or 1


Input Format

Firts and only argument A is a 2D array of size n * m.


Output Format

Return an integer denoting the number of unique paths from (1, 1) to (n, m).


Example Input

Input 1:

 A = [
        [0, 0, 0]
        [0, 1, 0]
        [0, 0, 0]
     ]
Input 2:

 A = [
        [0, 0, 0]
        [1, 1, 1]
        [0, 0, 0]
     ]


Example Output

Output 1:

 2
Output 2:

 0


Example Explanation

Explanation 1:

 Possible paths to reach (n, m): {(1, 1), (1, 2), (1, 3), (2, 3), (3, 3)} and {(1 ,1), (2, 1), (3, 1), (3, 2), (3, 3)}
 So, the total number of unique paths is 2.
Explanation 2:

 It is not possible to reach (n, m) from (1, 1). So, ans is 0.
 */
public class UniquePathsInGrid {
    public static void main(String[] args) {
        UniquePathsInGrid pathsInGrid = new UniquePathsInGrid();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                                                    new ArrayList<>(Arrays.asList(0, 0, 0)),
                                                    new ArrayList<>(Arrays.asList(0, 1, 0)),
                                                    new ArrayList<>(Arrays.asList(0, 0, 0))));

        System.out.println("Return an integer denoting the number of unique paths from (1, 1) to (n, m)");
        int[][] dp = new int[arr.size()][arr.get(0).size()];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        System.out.println(pathsInGrid.waysWithObstacles(arr,0,0,dp));
        System.out.println(pathsInGrid.uniquePathsWithObstacles(arr));
    }

    private int uniquePathsWithObstacles(ArrayList<ArrayList<Integer>> arr) {
        int n = arr.size();
        int m = arr.get(0).size();
        int[][] dp = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr.get(i).get(j) == 1) {
                    dp[i][j] = 0;
                } else if (i == 0 && j == 0) {
                    dp[i][j] = 1;
                } else {
                    int fromTop = (i > 0) ? dp[i - 1][j] : 0;
                    int fromLeft = (j > 0) ? dp[i][j - 1] : 0;
                    dp[i][j] = fromTop + fromLeft;

                }
            }
        }
        return dp[n - 1][m - 1];

    }

    private int waysWithObstacles(ArrayList<ArrayList<Integer>> arr,int i,int j, int[][] dp) {
        int n = arr.size();
        int m = arr.get(0).size();

        // Out of bounds or obstacle
        if (i >= n || j >= m || arr.get(i).get(j) == 1) {
            return 0;
        }

        // Reached the destination
        if (i == n - 1 && j == m - 1) {
            return 1;
        }

        // Check memoization
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Recursively calculate paths from right and down
        int right = waysWithObstacles(arr, i, j + 1, dp);
        int down = waysWithObstacles(arr, i + 1, j, dp);
        dp[i][j] = right + down;

        return dp[i][j];
    }

}
