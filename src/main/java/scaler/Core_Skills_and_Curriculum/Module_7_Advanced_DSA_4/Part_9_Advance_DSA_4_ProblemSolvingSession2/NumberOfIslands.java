package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_9_Advance_DSA_4_ProblemSolvingSession2;

import javax.swing.plaf.IconUIResource;
import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. Number of islands
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a matrix of integers A of size N x M consisting of 0 and 1. A group of connected 1's forms an island. From a cell (i, j) such that A[i][j] = 1 you can visit any cell that shares a corner with (i, j) and value in that cell is 1.

More formally, from any cell (i, j) if A[i][j] = 1 you can visit:

(i-1, j) if (i-1, j) is inside the matrix and A[i-1][j] = 1.
(i, j-1) if (i, j-1) is inside the matrix and A[i][j-1] = 1.
(i+1, j) if (i+1, j) is inside the matrix and A[i+1][j] = 1.
(i, j+1) if (i, j+1) is inside the matrix and A[i][j+1] = 1.
(i-1, j-1) if (i-1, j-1) is inside the matrix and A[i-1][j-1] = 1.
(i+1, j+1) if (i+1, j+1) is inside the matrix and A[i+1][j+1] = 1.
(i-1, j+1) if (i-1, j+1) is inside the matrix and A[i-1][j+1] = 1.
(i+1, j-1) if (i+1, j-1) is inside the matrix and A[i+1][j-1] = 1.
Return the number of islands.

NOTE: Rows are numbered from top to bottom and columns are numbered from left to right.



Problem Constraints

1 <= N, M <= 100

0 <= A[i] <= 1



Input Format

The only argument given is the integer matrix A.



Output Format

Return the number of islands.



Example Input

Input 1:

 A = [
       [0, 1, 0]
       [0, 0, 1]
       [1, 0, 0]
     ]
Input 2:

 A = [
       [1, 1, 0, 0, 0]
       [0, 1, 0, 0, 0]
       [1, 0, 0, 1, 1]
       [0, 0, 0, 0, 0]
       [1, 0, 1, 0, 1]
     ]


Example Output

Output 1:

 2
Output 2:

 5


Example Explanation

Explanation 1:

 The 1's at position A[0][1] and A[1][2] forms one island.
 Other is formed by A[2][0].
Explanation 2:

 There 5 island in total.
 */
public class NumberOfIslands {
    public static void main(String[] args) {
        NumberOfIslands numberOfIslands = new NumberOfIslands();
        ArrayList<ArrayList<Integer>> A = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 1, 0)),
                new ArrayList<>(Arrays.asList(0, 0, 1)),
                new ArrayList<>(Arrays.asList(1, 0, 0))
        ));
        System.out.println("Return the number of islands.");
        System.out.println(numberOfIslands.findNumberOfIslands(A));
    }

    private int findNumberOfIslands(ArrayList<ArrayList<Integer>> A) {
        int ans = 0;
        int n = A.size();
        int m = A.get(0).size();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (A.get(i).get(j) == 1) {
                    dfs(A, i, j, n, m);
                    ans++;
                }
            }
        }
        return ans;
    }

    private void dfs(ArrayList<ArrayList<Integer>> A, int src, int dest, int n, int m) {
        // Boundary check
        if (src < 0 || dest < 0 || src >= n || dest >= m || A.get(src).get(dest) != 1)
            return;

        // Mark the cell as visited
        A.get(src).set(dest, 2);

        // Define the 8 possible moves (including diagonals)
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        // Recursively visit all 8 possible directions
        for (int k = 0; k < 8; k++) {
            dfs(A, src + dx[k], dest + dy[k], n, m);
        }
    }
}
