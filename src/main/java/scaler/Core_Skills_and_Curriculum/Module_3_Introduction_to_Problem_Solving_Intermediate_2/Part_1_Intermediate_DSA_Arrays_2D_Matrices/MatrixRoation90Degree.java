package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_1_Intermediate_DSA_Arrays_2D_Matrices;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
Problem Description
You are given a n x n 2D matrix A representing an image.

Rotate the image by 90 degrees (clockwise).

You need to do this in place.

Note: If you end up using an additional array, you will only receive partial score.



Problem Constraints
1 <= n <= 1000



Input Format
First argument is a 2D matrix A of integers



Output Format
Return the 2D rotated matrix.



Example Input
Input 1:

 [
    [1, 2],
    [3, 4]
 ]
Input 2:

 [
    [1, 2, 3],
    [4, 5, 6],
    [7, 8, 9]
 ]


Example Output
Output 1:

 [
    [3, 1],
    [4, 2]
 ]
Output 2:

 [
    [7, 4, 1],
    [8, 5, 2],
    [9, 6, 3]
 ]


Example Explanation
Explanation 1:

 After rotating the matrix by 90 degree:
 1 goes to 2, 2 goes to 4
 4 goes to 3, 3 goes to 1
Explanation 2:

 After rotating the matrix by 90 degree:
 1 goes to 3, 3 goes to 9
 2 goes to 6, 6 goes to 8
 9 goes to 7, 7 goes to 1
 8 goes to 4, 4 goes to 2
 */
public class MatrixRoation90Degree {
    public static void main(String[] args) {
        MatrixRoation90Degree matrixTranspose = new MatrixRoation90Degree();

        List<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1, 2, 3)),
                        new ArrayList<>(Arrays.asList(4, 5, 6)),
                        new ArrayList<>(Arrays.asList(7, 8, 9))
                )
        );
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
        /*List<ArrayList<Integer>> arr = new ArrayList<>(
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
        );*/
        System.out.println("return the transpose of 2D Aarrys="+matrixTranspose.rotateMatrix(arr));
    }

    private  List<ArrayList<Integer>> rotateMatrix(List<ArrayList<Integer>> arr) {
        for(int i=0;i<arr.size();i++){
            for(int j=i+1;j<arr.size();j++){
              int temp = arr.get(i).get(j);
              arr.get(i).set(j,arr.get(j).get(i));
              arr.get(j).set(i, temp);

            }
        }
            // Reverse each row to complete the rotation
           /* for (ArrayList<Integer> row : arr) {
                Collections.reverse(row);
            }*/
           for(int i=0;i<arr.size();i++) {
               int start = 0;
               int end = arr.size() - 1;
               while (start<end){
                   int temp = arr.get(i).get(start);
                   arr.get(i).set(start,arr.get(i).get(end));
                   arr.get(i).set(end, temp);
                   start ++;
                   end --;
               }
           }



        return arr;
    }
}
