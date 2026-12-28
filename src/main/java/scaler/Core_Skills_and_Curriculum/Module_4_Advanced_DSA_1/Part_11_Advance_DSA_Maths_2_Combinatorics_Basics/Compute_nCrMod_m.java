package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_11_Advance_DSA_Maths_2_Combinatorics_Basics;
/*
Problem Description
Given three integers A, B, and C, where A represents n, B represents r, and C represents m, find and return the value of nCr % m where nCr % m = (n!/((n-r)!*r!))% m.

x! means factorial of x i.e. x! = 1 * 2 * 3... * x.



Problem Constraints
1 <= A * B <= 106

1 <= B <= A

1 <= C <= 106



Input Format
The first argument given is integer A ( = n).
The second argument given is integer B ( = r).
The third argument given is integer C ( = m).


Output Format
Return the value of nCr % m.



Example Input
Input 1:

 A = 5
 B = 2
 C = 13
Input 2:

 A = 6
 B = 2
 C = 13


Example Output
Output 1:

 10
Output 2:

 2


Example Explanation
Explanation 1:

 The value of 5C2 % 11 is 10.
Explanation 2:

 The value of 6C2 % 13 is 2.


 */
public class Compute_nCrMod_m {
    public static void main(String[] args) {
        Compute_nCrMod_m cnr = new Compute_nCrMod_m();
       // int A = 5, B = 2, C = 13;
        int A = 41, B = 27, C = 143;
        System.out.println("Return the value of nCr % m.="+cnr.findCombinatories(A,B,C));
    }

    private int findCombinatories(int a, int b, int c) {

        int[][] arr = new int[a+1][b+1];

        for(int i=0;i<=a;i++){
            for(int j=0;j<=b;j++){
                if(j==0)
                    arr[i][j] = 1;
                else if(j>i)
                    arr[i][j] =0;
                else if(i==j)
                    arr[i][j] = 1;
                else
                    arr[i][j] = (arr[i-1][j-1] + arr[i-1][j])% c;
            }
        }
        return arr[a][b];
    }


   /* Approach -> Simple Pascal Triangle Approach
    T.C -> "O(A*B)"
    S.C -> "O(A*B)"*/

    public class Solution {
        public int solve(int A, int B, int C) {
            int[][] ans = new int[A+1][B+1];

            for(int i=0 ; i<=A ; i++){
                ans[i][0] = 1;
                if(i<=B)
                    ans[i][i] = 1;
                for(int j=1 ; j<i && j <= B; j++){
                    ans[i][j] = (ans[i-1][j-1] + ans[i-1][j]) % C;
                }
            }

            return ans[A][B];
        }
    }

}
