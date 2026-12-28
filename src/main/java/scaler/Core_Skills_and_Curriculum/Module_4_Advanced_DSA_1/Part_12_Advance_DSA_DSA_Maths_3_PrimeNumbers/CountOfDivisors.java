package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_12_Advance_DSA_DSA_Maths_3_PrimeNumbers;

import java.util.Arrays;

/*
Problem Description
Given an array of integers A, find and return the count of divisors of each element of the array.

NOTE: The order of the resultant array should be the same as the input array.



Problem Constraints
1 <= length of the array <= 100000
1 <= A[i] <= 106



Input Format
The only argument given is the integer array A.



Output Format
Return the count of divisors of each element of the array in the form of an array.



Example Input
Input 1:

 A = [2, 3, 4, 5]
Input 2:

 A = [8, 9, 10]


Example Output
Output 1:

 [2, 2, 3, 2]
Output 1:

 [4, 3, 4]


Example Explanation
Explanation 1:

 The number of divisors of 2 : [1, 2], 3 : [1, 3], 4 : [1, 2, 4], 5 : [1, 5]
 So the count will be [2, 2, 3, 2].
Explanation 2:

 The number of divisors of 8 : [1, 2, 4, 8], 9 : [1, 3, 9], 10 : [1, 2, 5, 10]
 So the count will be [4, 3, 4].
 */
public class CountOfDivisors {
    public static void main(String[] args) {
        CountOfDivisors divisors = new CountOfDivisors();
        int[]  A = {2, 3, 4, 5};
        System.out.println("Return the count of divisors of each element of the array in the form of an array="+ Arrays.toString(divisors.countOfDivisors(A)));
    }
    /*
    The question asks us to count the number of divisors of numbers in a given Array.
    So the approach is to just go to every multiple of curr number and add 1 (since it is one of the divisor of that number )
    Steps::
    1.  first get the max of the Arr to calculate the number of divisors till that number
    2. have an array to store these divisor (map of the divisors against the index which is the number itself )
    So cf[5] = {0,1, 2, 2, 3, 2} ( 0 => 0 divisors, 1 => 1 divisor, 2 => 2 divisor(1,2), ...)
    3. So to calulate this cf array we will go from 1 to maxArr and for every number go to its multiple using seive of eratosthenes
    4. Lastly just go through your arr and get the cf[arr[i]]
     */
    private int[] countOfDivisors(int[] A) {
        int n = A.length;
        int maxArr = A[0];
        for(int i : A){
            maxArr = Math.max(i , maxArr);
        }
        int[] cf = new int[maxArr+1];
        for(int i = 1; i<= maxArr; i++){
            for(int j = i ; j<= maxArr; j+= i){
                cf[j]++;
            }
        }
        int[] ans = new int[n];
        for(int i =0; i< n; i++){
            ans[i]= cf[A[i]];
        }
        return ans;

    }


    private int[] burteForeceCountOfDivisors(int[] A) {
         int[] count = new int[A.length];
         for(int i=0;i<A.length;i++){
            count[i] = countOfFactor(A[i]);
        }
        return count;
    }

    private int countOfFactor(int n) {
        int count =0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count ++;
            }
        }
        return count;
    }
}
