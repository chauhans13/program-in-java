package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_10_Advance_DSA_Maths_1_Modular_Arithmetic_GCD;

import java.util.HashMap;
import java.util.Map;

/*
Problem Description
Given an array of integers A and an integer B, find and return the number of pairs in A whose sum is divisible by B.

Since the answer may be large, return the answer modulo (109 + 7).

Note: Ensure to handle integer overflow when performing the calculations.


Problem Constraints
1 <= length of the array <= 100000
1 <= A[i] <= 109
1 <= B <= 106



Input Format
The first argument given is the integer array A.
The second argument given is the integer B.



Output Format
Return the total number of pairs for which the sum is divisible by B modulo (109 + 7).



Example Input
Input 1:

 A = [1, 2, 3, 4, 5]
 B = 2
Input 2:

 A = [5, 17, 100, 11]
 B = 28


Example Output
Output 1:

 4
Output 2:

 1


Example Explanation
Explanation 1:
 All pairs which are divisible by 2 are (1,3), (1,5), (2,4), (3,5).
 So total 4 pairs.
Explanation 2:
 There is only one pair which is divisible by 28 is (17, 11)
 */
public class PairSumDivisible_by_M {
    public static void main(String[] args) {

        PairSumDivisible_by_M byM = new PairSumDivisible_by_M();
        //output 4
        int[] arr = {1, 2, 3, 4, 5};
        int m = 2;
        //output 1
        /*int[] arr = {5, 17, 100, 11};
        int m = 28;*/
        System.out.println(" find and return the number of pairs in A whose sum is divisible by B="+byM.findPairs(arr,m));
    }

    private int findPairs(int[] arr, int m) {
        int mod = 1000000007;
        HashMap<Integer,Long> hmap = new HashMap<Integer,Long>();

        for(int i=0;i<arr.length;i++){
            int n = arr[i]%m;
            if(hmap.containsKey(n)){
                hmap.put(n, hmap.get(n)+1);
            }
            else{
                hmap.put(n, 1l);
            }
        }
        long c=0;
        long x=0;
        if(hmap.containsKey(0)){

            x = hmap.get(0)%mod;

            c += ((x*(x-1))/2);
        }
        if(m%2==0){
            if(hmap.containsKey(m/2)){
                x = hmap.get(m/2);
                x = x%mod;
                c += ((x*(x-1))/2)%mod;
            }
        }

        for(int i=1;i<(m+1)/2;i++){
            if(hmap.containsKey(i)&&hmap.containsKey(m-i)){
                c+=( hmap.get(i)*hmap.get(m-i))%mod;
            }

        }
        return (int)(c)%mod;

    }

    private int findPairs_another(int[] arr, int m) {
        int n = arr.length;
        int[] freq=new int[m];
        int ans=0;
        for(int i=0;i<n;i++){
            int val=arr[i]%m;
            int pair;
            if(val==0){
                pair=0;
            }
            else{
                pair=m-val;
            }
            ans+=freq[pair];
            freq[val]++;
        }
        return (ans)%1000000007;

    }
}
