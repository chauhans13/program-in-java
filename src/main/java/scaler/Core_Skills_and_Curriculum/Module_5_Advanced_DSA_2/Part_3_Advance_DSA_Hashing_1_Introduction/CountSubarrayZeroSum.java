package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_5_Advance_DSA_Hashing_1_Introduction;

import java.util.*;

/*
Count Subarray Zero Sum
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given an array A of N integers.

Find the count of the subarrays in the array which sums to zero. Since the answer can be very large, return the remainder on dividing the result with 109+7


Problem Constraints
1 <= N <= 105
-109 <= A[i] <= 109


Input Format
Single argument which is an integer array A.


Output Format
Return an integer.


Example Input
Input 1:

 A = [1, -1, -2, 2]
Input 2:

 A = [-1, 2, -1]


Example Output
Output 1:

3
Output 2:

1


Example Explanation
Explanation 1:

 The subarrays with zero sum are [1, -1], [-2, 2] and [1, -1, -2, 2].
Explanation 2:

 The subarray with zero sum is [-1, 2, -1].
 */
public class CountSubarrayZeroSum {
    public static void main(String[] args) {
        CountSubarrayZeroSum query = new CountSubarrayZeroSum();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, -1, -2, 2));
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-1, 2, -1));

        System.out.println("Find the count of the subarrays in the array which sums to zero="+query.findCountOfSubArrayZeroSum(arr));
    }

    private int findCountOfSubArrayZeroSum(ArrayList<Integer> arr) {
        int mod=1000000007;
        int n=arr.size();
        int pf[]=new int[n];
        long count=0;
        pf[0]=arr.get(0);
        for(int i=1;i<n;i++){
            pf[i]=arr.get(i)+pf[i-1];
        }
        HashMap<Integer,Integer>hm=new HashMap<>();
        hm.put(0,1);
        for(int i=0;i<n;i++){
            if(hm.containsKey(pf[i])){
                count+=hm.get(pf[i]);
                count%=mod;
                hm.put(pf[i],hm.get(pf[i])+1);
            }else{
                hm.put(pf[i],1);
            }
        }
        return (int)count;

    }
}
