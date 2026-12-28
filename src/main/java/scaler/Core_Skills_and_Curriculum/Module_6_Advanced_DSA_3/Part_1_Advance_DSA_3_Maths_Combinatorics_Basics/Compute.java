package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_1_Advance_DSA_3_Maths_Combinatorics_Basics;
/*
Q3. Compute nCr % m
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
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
public class Compute {
    public static void main(String[] args) {
        Compute compute = new Compute();
       // int n = 5, r = 2, m=13;
        int n = 38, r = 5, m=81;
        System.out.println("Compute the Return the value of nCr % m.="+compute.computeCombination(n,r,m));
    }

    private int computeCombination(int n, int r, int m) {
        /*int result = 0;
        result = (fact(n)/((fact(n-r)) * fact(r)));
        return result%m;*/
        int[][] arr = new int[n+1][r+1];
        for(int i=0;i<=n;i++){
            for(int j=0;j<=Math.min(i,r);j++){
                if(j==0 || i==j){
                    arr[i][j] = 1;
                }else{
                    arr[i][j] = (arr[i-1][j-1] + arr[i-1][j])%m;
                }
            }
        }
        return arr[n][r];
    }
    private int fact(int n){
        int res =1;
        while(n!=0){
            res *=n;
            n--;
        }
        return res;
    }
}
