package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_2_Advance_DSA_Arrays_Two_Dimensional;
/*
Problem Description
Given a 2D Matrix A of dimensions N*N, we need to return the sum of all possible submatrices.



Problem Constraints
1 <= N <=30

0 <= A[i][j] <= 10



Input Format
Single argument representing a 2-D array A of size N x N.



Output Format
Return an integer denoting the sum of all possible submatrices in the given matrix.



Example Input
Input 1:
A = [ [1, 1]
      [1, 1] ]
Input 2:
A = [ [1, 2]
      [3, 4] ]


Example Output
Output 1:
16
Output 2:
40


Example Explanation
Example 1:
Number of submatrices with 1 elements = 4, so sum of all such submatrices = 4 * 1 = 4
Number of submatrices with 2 elements = 4, so sum of all such submatrices = 4 * 2 = 8
Number of submatrices with 3 elements = 0
Number of submatrices with 4 elements = 1, so sum of such submatrix = 4
Total Sum = 4+8+4 = 16
Example 2:
The submatrices are [1], [2], [3], [4], [1, 2], [3, 4], [1, 3], [2, 4] and [[1, 2], [3, 4]].
Total sum = 40
 */
public class SumAllSubmatrices {
    public static void main(String[] args) {
        SumAllSubmatrices sum = new SumAllSubmatrices();
        //output 16
        int[][] arr ={{1,1},{1,1}};
        //output 40
        //int[][] arr ={{1,2},{3,4}};
        System.out.println("We need to return the sum of all possible submatrices="+sum.sumOfSubmatrices(arr));
    }

    private int sumOfSubmatrices(int[][] arr) {
        int ans =0;
        int n = arr.length;
        int m = arr[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                //int tl = (i+1)*(j*1);
                //int br = (n-i) * (m-j);
                //int feq = tl * br;
                int feq = (i+1)*(j+1)*(n-i)*(m-j);
                int contribution = feq * arr[i][j];
                ans +=contribution;
            }
        }
        return ans;
    }
    public int solve(int[][] A) {
        int n = A.length;
        int m = A[0].length;
        int sum = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                int k = (i+1)*(j+1)*(n-i)*(m-j);
                sum = sum + k * A[i][j];
            }
        }
        return sum;
    }
}
