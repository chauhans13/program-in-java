package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_4_Advance_DSA_Hashing_2_Problem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
Q3. Subarray Sum Equals K
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an array of integers A and an integer B.
Find the total number of subarrays having sum equals to B.


Problem Constraints

 1 <= length of the array <= 50000
-1000 <= A[i] <= 1000


Input Format

The first argument given is the integer array A.
The second argument given is integer B.


Output Format

Return the total number of subarrays having sum equals to B.


Example Input

Input 1:
A = [1, 0, 1]
B = 1
Input 2:
A = [0, 0, 0]
B = 0


Example Output

Output 1:
4
Output 2:
6


Example Explanation

Explanation 1:
[1], [1, 0], [0, 1] and [1] are four subarrays having sum 1.
Explanation 1:
All the possible subarrays having sum 0.
 */
public class SubarraySumEqualsK {
    public static void main(String[] args) {
        SubarraySumEqualsK equalsK = new SubarraySumEqualsK();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 0, 1));
        int K = 1;
        System.out.println("Return the total number of subarrays having sum equals to B");
        System.out.println(equalsK.countSubArrayCountEqualToK(arr,K));
    }

    private int countSubArrayCountEqualToK(ArrayList<Integer> arr, int K) {
        int count = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=1;i<arr.size();i++){
              arr.set(i,arr.get(i-1)+arr.get(i));
        }
        for(int i=0;i<arr.size();i++){
            if(arr.get(i) == K)
                count ++;
            if(map.containsKey(arr.get(i) - K)) {
                count +=map.get(arr.get(i) -K);
            }
            if(map.containsKey(arr.get(i))) {
                map.put(arr.get(i), map.get(arr.get(i)) + 1);
            }else{
                map.put(arr.get(i),1);
            }
        }
        return count%1000000007;
    }

    public int solve(int[] A, int B) {
        Map<Integer, Integer> prevSum = new HashMap<Integer, Integer>();
        prevSum.put(0, 1);
        int currSum = 0, ans = 0;
        for(int i = 0 ; i < A.length ; i++){
            currSum += A[i];
            if(prevSum.containsKey(currSum - B)){
                ans += prevSum.get(currSum - B);
            }
            prevSum.put(currSum, prevSum.getOrDefault(currSum, 0) + 1);
        }
        return ans;
    }
}
