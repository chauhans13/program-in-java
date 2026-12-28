package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_1_Intermediate_DSA_Arrays_2D_Matrices;

import java.util.ArrayList;
import java.util.Arrays;
/*
Problem Description

You are given two matrices A & B of same size, you have to return another matrix which is the sum of A and B.
Note: Matrices are of same size means the number of rows and number of columns of both matrices are equal.

The Following will give you an idea of matrix addition:



Problem Constraints

1 <= A.size(), B.size() <= 1000 1 <= A[i].size(), B[i].size() <= 1000 1 <= A[i][j], B[i][j] <= 1000
Input Format

The first argument is the 2D integer array A The second argument is the 2D integer array B
Output Format

You have to return a vector of vector of integers after doing required operations.
Example Input

Input 1:
A = [[1, 2, 3],
     [4, 5, 6],
     [7, 8, 9]]

B = [[9, 8, 7],
     [6, 5, 4],
     [3, 2, 1]]

Input 2:
A = [[1, 2, 3],
     [4, 1, 2],
     [7, 8, 9]]

B = [[9, 9, 7],
     [1, 2, 4],
     [4, 6, 3]]

Example Output

Output 1:
[[10, 10, 10],
 [10, 10, 10],
 [10, 10, 10]]
Output 2:
[[10, 11, 10],
 [5,   3,  6],
 [11, 14, 12]]
Example Explanation

Explanation 1:
A + B = [[1+9, 2+8, 3+7],
         [4+6, 5+5, 6+4],
         [7+3, 8+2, 9+1]]
      = [[10, 10, 10],
         [10, 10, 10],
         [10, 10, 10]].
Explanation 2:
A + B = [[1+9, 2+9, 3+7],
         [4+1, 1+2, 2+4],
         [7+4, 8+6, 9+3]]
      = [[10, 11, 10],
         [5,   3,  6],
         [11, 14, 12]].
 */
public class AddMatrices {
    public static void main(String[] args) {

        AddMatrices sum = new AddMatrices();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1,2,3)),
                        new ArrayList<>(Arrays.asList(4,5,6)),
                        new ArrayList<>(Arrays.asList(7,8,9))
                )
        );

        ArrayList<ArrayList<Integer>> arr1 = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1,2,3)),
                        new ArrayList<>(Arrays.asList(4,5,6)),
                        new ArrayList<>(Arrays.asList(7,8,9))
                )
        );

        System.out.println("perform scalar multiplication of matrix A with an integer B.="+sum.perforAddtionMatrix(arr,arr1));

    }

    private ArrayList<ArrayList<Integer>>  perforAddtionMatrix(ArrayList<ArrayList<Integer>> A, ArrayList<ArrayList<Integer>> B) {
        int rows = A.size();
        int cols = A.get(0).size(); // Assuming all inner ArrayLists have the same size

        ArrayList<ArrayList<Integer>> result = new ArrayList<>(rows);

        for (int i = 0; i < rows; i++) {
            ArrayList<Integer> newRow = new ArrayList<>(cols);
            for (int j = 0; j < cols; j++) {
                int sum = A.get(i).get(j) + B.get(i).get(j);
                newRow.add(sum);
            }
            result.add(newRow);
        }

        return result;
    }

}
