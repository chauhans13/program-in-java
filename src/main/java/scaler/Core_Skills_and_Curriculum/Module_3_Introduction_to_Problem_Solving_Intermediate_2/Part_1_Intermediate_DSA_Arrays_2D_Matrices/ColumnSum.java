package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_1_Intermediate_DSA_Arrays_2D_Matrices;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Problem Description
You are given a 2D integer matrix A, return a 1D integer array containing column-wise sums of original matrix.



Problem Constraints
1 <= A.size() <= 103

1 <= A[i].size() <= 103

1 <= A[i][j] <= 103



Input Format
First argument is a 2D array of integers.(2D matrix).



Output Format
Return an array containing column-wise sums of original matrix.



Example Input
Input 1:

[1,2,3,4]
[5,6,7,8]
[9,2,3,4]


Example Output
Output 1:

{15,10,13,16}


Example Explanation
Explanation 1

Column 1 = 1+5+9 = 15
Column 2 = 2+6+2 = 10
Column 3 = 3+7+3 = 13
Column 4 = 4+8+4 = 16

 */
public class ColumnSum {
    public static void main(String[] args) {

        ColumnSum sum = new ColumnSum();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1,2,3,4)),
                        new ArrayList<>(Arrays.asList(5,6,7,8)),
                        new ArrayList<>(Arrays.asList(9,2,3,4))
                )
        );
        System.out.println("column-wise sums of original matrix="+sum.columWisedSumWhenColumnLinner(arr));
        System.out.println("column-wise sums of original matrix="+sum.columWisedSumWhenColumnNotLinner(arr));
    }

    private ArrayList<Integer> columWisedSumWhenColumnNotLinner(ArrayList<ArrayList<Integer>> arr) {
        int rows = arr.size();
        // if cols not inner ArrayLists
        int cols =getMaxCols(arr);

        ArrayList<Integer> columWiseSum = new ArrayList<>();
        for (int j = 0; j < cols; j++) {
            int sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += arr.get(i).get(j);
            }
            columWiseSum.add(sum);
        }
        return columWiseSum;
    }

    public static int getMaxCols(ArrayList<ArrayList<Integer>> arr) {
        int maxCols = 0;
        for (ArrayList<Integer> row : arr) {
            maxCols = Math.max(maxCols, row.size());
        }
        return maxCols;
    }

    private ArrayList<Integer> columWisedSumWhenColumnLinner(ArrayList<ArrayList<Integer>> arr) {
        int rows = arr.size();
        // Assuming all inner ArrayLists have the same size
        int cols = arr.get(0).size();

        ArrayList<Integer> columWiseSum = new ArrayList<>();
        for (int j = 0; j < cols; j++) {
         int sum = 0;
        for (int i = 0; i < rows; i++) {
          sum += arr.get(i).get(j);
        }
        columWiseSum.add(sum);
    }
        return columWiseSum;
    }
}
