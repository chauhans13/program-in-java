package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_6_Intermediate_DSA_Interview_Problems;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
You are given a 2D integer matrix A, make all the elements in a row or column zero if the A[i][j] = 0. Specifically, make entire ith row and jth column zero.



Problem Constraints
1 <= A.size() <= 103

1 <= A[i].size() <= 103

0 <= A[i][j] <= 103



Input Format
First argument is a 2D integer matrix A.



Output Format
Return a 2D matrix after doing required operations.



Example Input
Input 1:

[1,2,3,4]
[5,6,7,0]
[9,2,0,4]


Example Output
Output 1:

[1,2,0,0]
[0,0,0,0]
[0,0,0,0]


Example Explanation
Explanation 1:

A[2][4] = A[3][3] = 0, so make 2nd row, 3rd row, 3rd column and 4th column zero.
 */
public class RowToColumnZero {
    public static void main(String[] args) {
        RowToColumnZero zero = new RowToColumnZero();
        ArrayList<ArrayList<Integer>> towD = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1,2,3,4)),
                new ArrayList<>(Arrays.asList(5,6,7,0)),
                new ArrayList<>(Arrays.asList(9,2,0,4))
                ));
        /*output:
                [1,2,0,0]
                [0,0,0,0]
                [0,0,0,0]*/
        System.out.println(" make all the elements in a row or column zero if the A[i][j] = 0="+zero.makeColumnAndRowZero(towD));

    }

    private ArrayList<ArrayList<Integer>> makeColumnAndRowZero(ArrayList<ArrayList<Integer>> towD) {
        int row = towD.size();
        int col = towD.get(0).size();
//////////////row
            for(int i=0;i<row;i++){
                boolean flag =false;
                for(int j=0;j<col;j++){
                    if(towD.get(i).get(j) == 0){
                        flag =true;
                        break;
                        //towD.get(i).set(j,-1);
                    }
                }
                if(flag){
                    for(int j=0;j<col;j++){
                        if(towD.get(i).get(j) != 0){
                            towD.get(i).set(j,-1);
                        }
                    }
                }
            }
//////////////Column
        for(int i=0;i<col;i++){
            boolean flag =false;
            for(int j=0;j<row;j++){
                if(towD.get(j).get(i) == 0){
                    flag =true;
                    break;

                }
            }
            if(flag){
                for(int j=0;j<row;j++){
                    if(towD.get(j).get(i) != 0){
                        towD.get(j).set(i,-1);
                    }
                }
            }
        }

        for(int i=0;i<row;i++) {
            for (int j = 0; j < col; j++) {
                if(towD.get(i).get(j) < 0){
                    towD.get(i).set(j,0);
                }
            }
        }
        return towD;
    }
}
