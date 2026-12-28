package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_1_Intermediate_DSA_Arrays_2D_Matrices;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Problem Description
Give a N * N square matrix A, return an array of its anti-diagonals. Look at the example for more details.


Problem Constraints
1<= N <= 1000
1<= A[i][j] <= 1e9


Input Format
Only argument is a 2D array A of size N * N.


Output Format
Return a 2D integer array of size (2 * N-1) * N, representing the anti-diagonals of input array A.
The vacant spaces in the grid should be assigned to 0.


Example Input
Input 1:
1 2 3
4 5 6
7 8 9
Input 2:

1 2
3 4


Example Output
Output 1:
1 0 0
2 4 0
3 5 7
6 8 0
9 0 0
Output 2:

1 0
2 3
4 0


Example Explanation
For input 1:
The first anti diagonal of the matrix is [1 ], the rest spaces shoud be filled with 0 making the row as [1, 0, 0].
The second anti diagonal of the matrix is [2, 4 ], the rest spaces shoud be filled with 0 making the row as [2, 4, 0].
The third anti diagonal of the matrix is [3, 5, 7 ], the rest spaces shoud be filled with 0 making the row as [3, 5, 7].
The fourth anti diagonal of the matrix is [6, 8 ], the rest spaces shoud be filled with 0 making the row as [6, 8, 0].
The fifth anti diagonal of the matrix is [9 ], the rest spaces shoud be filled with 0 making the row as [9, 0, 0].
For input 2:

The first anti diagonal of the matrix is [1 ], the rest spaces shoud be filled with 0 making the row as [1, 0, 0].
The second anti diagonal of the matrix is [2, 4 ], the rest spaces shoud be filled with 0 making the row as [2, 4, 0].
The third anti diagonal of the matrix is [3, 0, 0 ], the rest spaces shoud be filled with 0 making the row as [3, 0, 0].
 */
public class AntiDiagonals {
    public static void main(String[] args) {
        AntiDiagonals sum = new AntiDiagonals();
        List<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1 ,2, 3)),
                        new ArrayList<>(Arrays.asList(4 ,5 ,6)),
                        new ArrayList<>(Arrays.asList(7 ,8 ,9))
                )
        );
       // System.out.println("find the sum of all the Anti diagonal elements of Aarrys="+sum.sumOfAllAntiDiagonal(arr));

        System.out.println("Return an array of its anti-diagonals="+sum.returnAntiDiagonals(arr));
    }

    private List<ArrayList<Integer>> returnAntiDiagonals(List<ArrayList<Integer>> arr) {


        int l = arr.size();
        ArrayList<ArrayList<Integer>> res = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < 2 * l - 1; ++i) {
            int offset = i < l ? 0 : i - l + 1;
            ArrayList<Integer> row = new ArrayList<Integer>();
            int k=0;
            for (int j = offset; j <= i - offset; ++j) {
                row.add(arr.get(j).get(i - j));
                k++;
            }
            for(int j = k; j< l ;j++){
                row.add(0);
            }
            res.add(row);
        }
        return res;
    }

    private void printSqureAntiDiagonal(List<ArrayList<Integer>> arr) {
        int start =0;
        int end = arr.size()-1;
        while(end>=0){
            System.out.println(arr.get(start).get(end));
            start++;
            end--;
        }
    }

    private int sumOfAllAntiDiagonal(List<ArrayList<Integer>> arr) {
        int diagonalSum = 0;

        for(int i=0;i<arr.size();i++){
            diagonalSum+=arr.get(i).get(arr.size()-i-1);
        }
        return diagonalSum;
    }
}
