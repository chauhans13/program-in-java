package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_11_Advance_DSA_Maths_2_Combinatorics_Basics;

import java.util.Arrays;

/*
Q4. Pascal Triangle
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description

Write a program to print the pascal triangle up to A rows.



Problem Constraints

1 <= A <= 25



Input Format

The first argument is an integer A.



Output Format

Return a 2D array consisting of A rows whose each row contains A integers.



Example Input

Input 1:

A = 3
Input 2:

A = 5


Example Output

Output 1:

1 0 0
1 1 0
1 2 1
Output 2:

1 0 0 0 0
1 1 0 0 0
1 2 1 0 0
1 3 3 1 0
1 4 6 4 1


Example Explanation

Explanation 1:

Row 1 = 1 0 0
Row 2 = 1C0 1C1 0 = 1 1 0
Row 3 = 2C0 2C1 2C2 = 1 2 1
 */
public class PascalTriangle {
    public static void main(String[] args) {
        PascalTriangle triangle = new PascalTriangle();
         int n =3;
        System.out.println(" print the pascal triangle up to A rows.="+ Arrays.deepToString(triangle.findRowOfPascalTriangle(n)));
    }

    private int[][] findRowOfPascalTriangle(int A) {
        int[][]ans=new int[A][A];
        for(int i=0;i<A;i++){
            for(int j=0;j<=i;j++){
                if(i==j){
                    ans[i][j]=1;
                }
                else if(j==0){
                    ans[i][j]=1;
                }
                else{
                    ans[i][j]=ans[i-1][j]+ans[i-1][j-1];
                }
            }
        }
        return ans;

    }
}
