package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_2_Advance_DSA_Arrays_Two_Dimensional;
/*
Problem Description
Given an integer A, generate a square matrix filled with elements from 1 to A2 in spiral order and return the generated square matrix.



Problem Constraints
1 <= A <= 1000



Input Format
First and only argument is integer A


Output Format
Return a 2-D matrix which consists of the elements added in spiral order.



Example Input
Input 1:

1
Input 2:

2
Input 3:

5


Example Output
Output 1:

[ [1] ]
Output 2:

[ [1, 2],
  [4, 3] ]
Output 2:

[ [1,   2,  3,  4, 5],
  [16, 17, 18, 19, 6],
  [15, 24, 25, 20, 7],
  [14, 23, 22, 21, 8],
  [13, 12, 11, 10, 9] ]


Example Explanation
Explanation 1:

Only 1 is to be arranged.
Explanation 2:

1 --> 2
      |
      |
4<--- 3
Explanation 3:


 */
public class SpiralOrderMatrix2D {
    public static void main(String[] args) {
        SpiralOrderMatrix2D spiralOrderMatrix2D = new SpiralOrderMatrix2D();
        int A = 5;
        System.out.println("print Spiral 2D Matrix="+spiralOrderMatrix2D.generateMatrix(A));
    }

    private int[][] generateMatrix(int A) {
        int[][] spiralMat= new int[A][A];
        int i=0,j=0;
        int counter =1;
        while(A>1) {
            // add row wise up word
            for (int idx = 1; idx < A; idx++) {
                spiralMat[i][j] = counter;
                counter++;
                j++;
            }
            // add colum wise - down word
            for (int idx = 1; idx < A; idx++) {
                spiralMat[i][j] = counter;
                counter++;
                i++;
            }
            // add row wise - back word
            for (int idx = 1; idx < A; idx++) {
                spiralMat[i][j] = counter;
                counter++;
                j--;
            }
            // add colum wise - up word
            for (int idx = 1; idx < A; idx++) {
                spiralMat[i][j] = counter;
                counter++;
                i--;
            }
            A = A-2;
            i++;
            j++;
        }
        if(A==1){
            spiralMat[i][j] = counter;
        }
        return spiralMat;
    }
}
