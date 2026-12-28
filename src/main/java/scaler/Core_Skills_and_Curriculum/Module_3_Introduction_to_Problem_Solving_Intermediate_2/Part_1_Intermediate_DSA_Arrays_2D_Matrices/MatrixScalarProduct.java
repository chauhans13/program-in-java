package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_1_Intermediate_DSA_Arrays_2D_Matrices;

import java.util.ArrayList;
import java.util.Arrays;
/*
Problem Description
You are given a matrix A and and an integer B, you have to perform scalar multiplication of matrix A with an integer B.


Problem Constraints
1 <= A.size() <= 1000

1 <= A[i].size() <= 1000

1 <= A[i][j] <= 1000

1 <= B <= 1000



Input Format
First argument is 2D array of integers A representing matrix.

Second argument is an integer B.



Output Format
You have to return a 2D array of integers after doing required operations.



Example Input
Input 1:

A = [[1, 2, 3],
     [4, 5, 6],
     [7, 8, 9]]
B = 2
Input 2:
A = [[1]]
B = 5


Example Output
Output 1:
[[2, 4, 6],
[8, 10, 12],
[14, 16, 18]]
Output 2:
[[5]]


Example Explanation
Explanation 1:
==> ( [[1, 2, 3],[4, 5, 6],[7, 8, 9]] ) * 2

==> [[2*1, 2*2, 2*3],
     [2*4, 2*5, 2*6],
     [2*7, 2*8, 2*9]]

==> [[2,   4,  6],
     [8,  10, 12],
     [14, 16, 18]]
Explanation 2:
==> ( [[1]] ) * 5

==> [[5*1]]

==> [[5]]


 */
public class MatrixScalarProduct {
    public static void main(String[] args) {

        MatrixScalarProduct sum = new MatrixScalarProduct();
       /* ArrayList<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1,2,3)),
                        new ArrayList<>(Arrays.asList(4,5,6)),
                        new ArrayList<>(Arrays.asList(7,8,9))
                )
        );
        int mutiplyer =2;*/
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(7)),
                        new ArrayList<>(Arrays.asList(10))
                )
        );
        int mutiplyer =4;
        System.out.println("perform scalar multiplication of matrix A with an integer B.="+sum.perforMultiplication(arr,mutiplyer));
        
    }

    private  ArrayList<ArrayList<Integer>> perforMultiplication(ArrayList<ArrayList<Integer>> arr, int mutiplyer) {

        for(int i=0;i<arr.size();i++){
            for(int j=0;j<arr.get(i).size();j++){
                arr.get(i).set(j,arr.get(i).get(j)*mutiplyer);
            }
        }
        return arr;
    }
}
