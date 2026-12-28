package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_1_Intermediate_DSA_Arrays_2D_Matrices;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Constraints
1 <= A.size() <= 103

1 <= A[i].size() <= 103

1 <= A[i][j] <= 103



Input Format
First argument A is a 2D array of integers.(2D matrix).



Output Format
Return an array containing row-wise sums of original matrix.



Example Input
Input 1:

[1,2,3,4]
[5,6,7,8]
[9,2,3,4]


Example Output
Output 1:

[10,26,18]


Example Explanation
Explanation 1

Row 1 = 1+2+3+4 = 10
Row 2 = 5+6+7+8 = 26
Row 3 = 9+2+3+4 = 18
 */
public class RowSum {
    public static void main(String[] args) {

        RowSum sum = new RowSum();
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1,2,3,4)),
                        new ArrayList<>(Arrays.asList(5,6,7,8)),
                        new ArrayList<>(Arrays.asList(9,2,3,4))
                )
        );
        System.out.println("Row-wise sums of original matrix="+sum.RowWisedSumWhenColumnLinner(arr));
       // System.out.println("Row-wise sums of original matrix="+sum.columWisedSumWhenColumnNotLinner(arr));
    }

    private ArrayList<Integer> RowWisedSumWhenColumnLinner(ArrayList<ArrayList<Integer>> arr) {
        ArrayList<Integer> rowSum = new ArrayList<>();
        for(int i=0;i<arr.size();i++){
            int sum =0;
            for(int j=0;j<arr.get(i).size();j++){
                sum +=arr.get(i).get(j);
            }
            rowSum.add(sum);
        }
        return rowSum;
    }
}
