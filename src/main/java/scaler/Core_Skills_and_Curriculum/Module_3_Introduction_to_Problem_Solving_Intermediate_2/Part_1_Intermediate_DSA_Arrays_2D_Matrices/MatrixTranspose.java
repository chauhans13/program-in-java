package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_1_Intermediate_DSA_Arrays_2D_Matrices;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/*
Problem Description
Given a 2D integer array A, return the transpose of A.

The transpose of a matrix is the matrix flipped over its main diagonal, switching the matrix's row and column indices.


Problem Constraints
1 <= A.size() <= 1000

1 <= A[i].size() <= 1000

1 <= A[i][j] <= 1000



Input Format
First argument is a 2D matrix of integers.



Output Format
You have to return the Transpose of this 2D matrix.



Example Input
Input 1:

A = [[1, 2, 3],[4, 5, 6],[7, 8, 9]]
Input 2:

A = [[1, 2],[1, 2],[1, 2]]


Example Output
Output 1:

[[1, 4, 7], [2, 5, 8], [3, 6, 9]]
Output 2:

[[1, 1, 1], [2, 2, 2]]


Example Explanation
Explanation 1:

Clearly after converting rows to column and columns to rows of [[1, 2, 3],[4, 5, 6],[7, 8, 9]]
 we will get [[1, 4, 7], [2, 5, 8], [3, 6, 9]].
Explanation 2:

After transposing the matrix, A becomes [[1, 1, 1], [2, 2, 2]]
 */
public class MatrixTranspose {
    public static void main(String[] args) {
        MatrixTranspose matrixTranspose = new MatrixTranspose();

        /*List<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1, 2, 3)),
                        new ArrayList<>(Arrays.asList(4, 5, 6)),
                        new ArrayList<>(Arrays.asList(7, 8, 9))
                )
        );*/
        //[[21,62,16,44,55,100,16,86,29],[62,72,85,35,14,1,89,15,73],[42,44,30,56,25,52,61,23,54],[5,35,12,35,55,74,50,50,80],[2,65,65,82,26,36,66,60,1],[18,1,16,91,42,11,72,97,35],[23,57,9,28,13,44,40,47,98]]
        /*List<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(21,62,16,44,55,100,16,86,29)),
                        new ArrayList<>(Arrays.asList(62,72,85,35,14,1,89,15,73)),
                        new ArrayList<>(Arrays.asList(42,44,30,56,25,52,61,23,54)),
                        new ArrayList<>(Arrays.asList(5,35,12,35,55,74,50,50,80)),
                        new ArrayList<>(Arrays.asList(2,65,65,82,26,36,66,60,1)),
                        new ArrayList<>(Arrays.asList(18,1,16,91,42,11,72,97,35)),
                        new ArrayList<>(Arrays.asList(23,57,9,28,13,44,40,47,98))
                )
        );*/
        //[[24,63,39,81,84,30],[21,64,95,6,88,73],[33,6,63,96,86,66],[62,88,23,52,94,77],[81,58,74,18,16,25],[26,40,88,64,72,23],[45,44,86,92,50,26],[64,34,83,26,29,68],[43,42,7,17,45,52],[94,25,62,19,95,77]]
        List<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(24,63,39,81,84,30)),
                        new ArrayList<>(Arrays.asList(21,64,95,6,88,73)),
                        new ArrayList<>(Arrays.asList(33,6,63,96,86,66)),
                        new ArrayList<>(Arrays.asList(62,88,23,52,94,77)),
                        new ArrayList<>(Arrays.asList(81,58,74,18,16,25)),
                        new ArrayList<>(Arrays.asList(26,40,88,64,72,23)),
                        new ArrayList<>(Arrays.asList(45,44,86,92,50,26)),
                        new ArrayList<>(Arrays.asList(64,34,83,26,29,68)),
                        new ArrayList<>(Arrays.asList(43,42,7,17,45,52)),
                        new ArrayList<>(Arrays.asList(94,25,62,19,95,77))
                )
        );
        System.out.println("return the transpose of 2D Aarrys="+matrixTranspose.returnTransposeMatrix(arr));
    }

    private  ArrayList<ArrayList<Integer>> returnTransposeMatrix(List<ArrayList<Integer>> arr) {
        ArrayList<ArrayList<Integer>> transport = new ArrayList<>();
        ArrayList<Integer> second = null;
        for(int j=0;j<arr.get(0).size();j++){
            second = new ArrayList<>();
            for(int i=0;i<arr.size();i++){
               second.add(arr.get(i).get(j));

            }
            transport.add(second);
        }
        return transport;
    }
}
