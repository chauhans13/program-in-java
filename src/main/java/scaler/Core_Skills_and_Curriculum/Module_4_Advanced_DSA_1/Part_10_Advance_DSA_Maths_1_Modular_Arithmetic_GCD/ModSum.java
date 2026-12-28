package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_10_Advance_DSA_Maths_1_Modular_Arithmetic_GCD;

import java.util.HashMap;
import java.util.Map;

/*
Problem Description
Given an array of integers A, calculate the sum of A [ i ] % A [ j ] for all possible i, j pairs. Return sum % (109 + 7) as an output.



Problem Constraints
1 <= length of the array A <= 105

1 <= A[i] <= 103



Input Format
The only argument given is the integer array A.



Output Format
Return a single integer denoting sum % (109 + 7).



Example Input
Input 1:

 A = [1, 2, 3]
Input 2:

 A = [17, 100, 11]


Example Output
Output 1:

 5
Output 2:

 61


Example Explanation
Explanation 1:

 (1 % 1) + (1 % 2) + (1 % 3) + (2 % 1) + (2 % 2) + (2 % 3) + (3 % 1) + (3 % 2) + (3 % 3) = 5

 */
public class ModSum {
    public static void main(String[] args) {
        ModSum modSum = new ModSum();
        int[] arr ={1, 2, 3};

        System.out.println("Calculate the sum of A [ i ] % A [ j ] for all possible i, j pairs="+modSum.calculateSumOfPairUsingButeforce(arr));

    }

    private int calculateSumOfPairUsingButeforce(int[] arr) {
        int mod = 1000000007;
        int n = arr.length;
        long result = 0;

        Map<Integer, Integer> map = new HashMap<>();

        // Iterate over the array to count occurrences
        for (int i = 0; i < n; i++)
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);

        // Iterate over the array to calculate the sum
        for (int i = 0; i < n; i++) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                int j = entry.getKey();
                int count = entry.getValue();

                result = (result + ((long) arr[i] % j) * count) % mod;
            }
        }

        return (int) result;
    }

    /*
Apporach explanation ---->

1. we want to iterate the for loop once once....so we want to use contribution technique

example -->

A = [ 1, 2 , 3 , 3 ]
what are the total number of unique pairs possible ??? ->
(1, 1 )  --> total number of these pairs = 1
(1, 2 )  --> total number of these pairs = 1
(1, 3 )  --> total number of these pairs = 2 ( since we have two 3's and we consider both 3 as different )
(2, 1 )  --> total number of these pairs = 1
(2, 2 )  --> total number of these pairs = 1
(2, 3 )  --> total number of these pairs = 2 ( since we have two 3's and we consider both 3 as different )
(3, 1 )  --> total number of these pairs = 2 ( since we have two 3's and we consider both 3 as different )
(3, 2 )  --> total number of these pairs = 2 ( since we have two 3's and we consider both 3 as different )
(3, 3 )  --> total number of these pairs = 2 ( since we have two 3's and we consider both 3 as different )

so, for pair (2, 3) ->
total number of pairs = 2
2 % 3 = 2
so, contribution of pair (2, 3) in overall final sum will be => total pairs * ( 2 % 3) = 2 * 2 = 4

so, for pair (3, 1) ->
total number of pairs = 2
3 % 1 = 0
so, contribution of pair (3, 1) in overall final sum will be => total pairs * ( 3 % 1) = 2 * 0 = 0

so, for pair (1, 2) ->
total number of pairs = 1
1 % 2 = 1
so, contribution of pair (1, 2) in overall final sum will be => total pairs * ( 1 % 2) = 1 * 1 = 1

So, from this we can generalise the below thing ------------------------------------------->
for A = [ 1, 2, 3, 3]
frequency of 1 = 1 ( total number of times 1 occur in the array = 1 )
frequency of 2 = 1 ( total number of times 2 occur in the array = 1 )
frequency of 3 = 2 ( total number of times 3 occur in the array = 2 )

so, for pair (2, 3) ->
frequency of 2 = 1 ( total number of times 2 occur in the array = 1 )
frequency of 3 = 2 ( total number of times 3 occur in the array = 2 )
total number of pairs possible with (2, 3) = frequency of 2 * frequency of 3 = 1 * 2 = 2
contribution of pair (2, 3) in overall final sum will be =>
= ( frequency of 2 * frequency of 3 ) * ( 2 % 3 )
= ( 1 * 2 ) * 2
= 2 * 2
= 4

so, for pair (3, 1) ->
frequency of 3 = 2 ( total number of times 3 occur in the array = 2 )
frequency of 1 = 1 ( total number of times 1 occur in the array = 1 )
total number of pairs possible with (3, 1) = frequency of 3 * frequency of 1 = 2 * 1 = 2
contribution of pair (3, 1) in overall final sum will be =>
= ( frequency of 3 * frequency of 1 ) * ( 3 % 1 )
= ( 2 * 1 ) * 0
= 2 * 0
= 0

so, for pair (1, 2) ->
frequency of 1 = 1 ( total number of times 1 occur in the array = 1 )
frequency of 2 = 1 ( total number of times 2 occur in the array = 1 )
total number of pairs possible with (1, 2) = frequency of 1 * frequency of 2 = 1 * 1 = 1
contribution of pair (1, 2) in overall final sum will be =>
= ( frequency of 1 * frequency of 2 ) * ( 1 % 2 )
= ( 1 * 1 ) * 1
= 1 * 1
= 1

Second example -------------------------------------------------------------------------------->

Lets just say A = [ 1, 1 , 2 , 2 , 2 , 3 , 3 , 3, 3]
then here -->
freq of 1 = 2
freq of 2 = 3
freq of 3 = 4

so, for pair ( 1, 3 ) -->
total number of pairs possible with (1, 3) = frequency of 1 * frequency of 3 = 2 * 4 = 8
contribution of pair (1, 3) in overall final sum will be =>
= ( frequency of 1 * frequency of 3 ) * ( 1 % 3 )
= ( 2 * 4 ) * 1
= 8 * 1
= 8

so, for pair ( 2, 3 ) -->
total number of pairs possible with (2, 3) = frequency of 1 * frequency of 3 = 2 * 4 = 8
contribution of pair (1, 3) in overall final sum will be =>
= ( frequency of 1 * frequency of 3 ) * ( 1 % 3 )
= ( 2 * 4 ) * 1
= 8 * 1
= 8

so, for pair ( 2, 2 ) -->
total number of pairs possible with (2, 2) = frequency of 2 * frequency of 2 = 3 * 3 = 9

contribution of pair (2, 2) in overall final sum will be =>
= ( frequency of 2 * frequency of 2 ) * ( 2 % 2 )
= ( 3 * 3 ) * 0
= 9 * 0
= 0

Since in 2, 2, 2 ->
first 2 can make pair with itself,
then first 2 can also make pair with second 2,
then first 2 can also make pair with third 2
so, first 2, can make 3 pairs of (2, 2)
similarly second 2 can make 3 pairs of ( 2, 2) and similarly third 2 can make 3 pairs

anyways, in overall sum contibution of (2,2) does not matter since 2 % 2 = 0

Now next step ---------------------------------------------------------------------------------->

Since, A[i] lies in the range of 1 <= A[i] <= 1000
so, A[i] values will be in b/w 1 and 1000
so, create a frequency array with size 1001 ( so it will have index from 0 to 1000 )
in frequency array -> leave 0th index as it is useless for us
traverse the Input array and fill the frequency count of each element at the same index of frequency array.

// initially all elements of freq_array are = 0
for( i= 0; i<n; i++ ) {
    freq_array[ A[i] ] += 1;  // this will help in increasing the count when the same element comes
}

then -> we should write -->

ans = 0
for( i=1; i<=1000; i++ ) {
    for( j=1; j<=1000; j++ ) {
        ans += ( freq_array[i] * freq_array[j] ) * ( i % j );
    }
}

Here, contribution of ( i, j ) pair in the overall final sum will be =>
total number of pairs possible with (i, j) = frequency of i * frequency of j
= ( frequency of i * frequency of j ) * ( i % j )

*/

    // Solution 1 ---> Implementing the brute force solution --------------------------------------------->
// this wil give time limit exceeded for hard test cases

    public class Solution {
        public int solve(int[] A) {
            int n = A.length;
            int [] sum = new int [ n ];
            int ques_mod_value = (int) 1e9 + 7;
            for( int i =0; i< n; i++ ) {
                int temp_sum = 0;
                for( int j=0; j<n; j++ ) {

                    temp_sum = ( temp_sum % ques_mod_value + (A[i] % A[j]) %ques_mod_value ) % ques_mod_value;
                }
                sum[i] = ( temp_sum % ques_mod_value );
            }
            int final_sum = 0;
            for(int i= 0; i<n; i++ ) {
                final_sum += (sum[i] % ques_mod_value);
            }
            return (final_sum % ques_mod_value);

        }
    }
}
