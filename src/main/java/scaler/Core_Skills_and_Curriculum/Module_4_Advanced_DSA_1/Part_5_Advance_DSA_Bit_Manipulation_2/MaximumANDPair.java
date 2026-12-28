package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_5_Advance_DSA_Bit_Manipulation_2;
/*
Problem Description
Given an array A. For every pair of indices i and j (i != j), find the maximum A[i] & A[j].


Problem Constraints
1 <= len(A) <= 105
1 <= A[i] <= 109


Input Format
The first argument is an integer array A.


Output Format
Return a single integer that is the maximum A[i] & A[j].


Example Input
Input 1:-
A = [53, 39, 88]
Input 2:-
A = [38, 44, 84, 12]


Example Output
Output 1:-
37
Output 2:-
36


Example Explanation
Explanation 1:-
53 & 39 = 37
39 & 88 = 0
53 & 88 = 16
Maximum among all these pairs is 37
Explanation 2:-
Maximum bitwise and among all pairs is (38, 44) = 36
 */
public class MaximumANDPair {
    public static void main(String[] args) {
        MaximumANDPair pair = new MaximumANDPair();
        int[] arr = {13,18,23,56,81,20,4,24,93};
        System.out.println("Return a single integer that is the maximum A[i] & A[j]="+pair.findMax(arr));
    }

    private int findMax(int[] arr) {
        int ans =0;

        for(int i=31;i>=0;i--){
            int count =0;
            for(int j=0;j<arr.length;j++){
                if(checkBit(arr[j],i)){
                    count ++;
                }
            }
           if(count>=2){
               ans |=(1<<i);
               for(int j=0;j<arr.length;j++){
                   if(!checkBit(arr[j],i)){
                       arr[j] =0;
                   }
               }
           }
        }

        return ans;
    }

    private boolean checkBit(int n, int bit) {
        if((n & (1<<bit))==0)
            return false;
        return true;
    }
}
