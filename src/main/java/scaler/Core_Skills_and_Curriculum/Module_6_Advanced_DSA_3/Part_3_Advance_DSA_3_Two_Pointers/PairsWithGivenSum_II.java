package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_3_Advance_DSA_3_Two_Pointers;
/*
Q3. Pairs with given sum II
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a sorted array of integers (not necessarily distinct) A and an integer B, find and return how many pair of integers ( A[i], A[j] ) such that i != j have sum equal to B.

Since the number of such pairs can be very large, return number of such pairs modulo (109 + 7).



Problem Constraints

1 <= |A| <= 100000

1 <= A[i] <= 10^9

1 <= B <= 10^9



Input Format

The first argument given is the integer array A.

The second argument given is integer B.



Output Format

Return the number of pairs for which sum is equal to B modulo (10^9+7).



Example Input

Input 1:

A = [1, 1, 1]
B = 2
Input 2:

A = [1, 5, 7, 10]
B = 8


Example Output

Output 1:

 3
Output 2:

 1


Example Explanation

Explanation 1:

 The pairs of A[i] and A[j] which sum up to 2 are (0, 1), (0, 2) and (1, 2).
 There are 3 pairs.
Explanation 2:

 There is only one pair, such that i = 0, and j = 2 sums up to 8.
 */
public class PairsWithGivenSum_II {
    public static void main(String[] args) {
        PairsWithGivenSum_II pairs = new PairsWithGivenSum_II();
        int[] arr = {1, 1, 1};
        int B = 2;
        System.out.println("Return the number of pairs for which sum is equal to B modulo (10^9+7).");
        System.out.println(pairs.countNumberOfPairsSumEqualToB(arr,B));
    }

    private int countNumberOfPairsSumEqualToB(int[] A, int B) {
        int n = A.length;
        int p1 = 0;
        int p2 = n - 1;
        long count = 0;
        long mod = 1000000007;
        while (p1 < p2) {
            if (A[p1] + A[p2] > B) {
                p2--;
            }
            else if (A[p1] + A[p2] < B) {
                p1++;
            }
            else {
// This is the case when we find a sum that's equal to B.
// What we have is a sorted array and the elements in the array does not necessarily be distinct.
// For eg: A = {1,1,2,2,4,4,4,6,6,7,7}  and B = 8.
// This is a sorted array and elements are not distinct.
// When p1 is at 0th index and p2 is at 10th index. We have got a pair of (1, 7)  whose sum is 8.
// After finding a pair, our task is to move the pointers. How and where do we move?
// If we move p1 to the right, we have got another pair (1, 7).
// If we do not move p1 and move p2 to left, we have got the same pair again.
// if we move both, we have got the same pair again.
// What we have seen is a same pair occurring 4 times. Why has this happened? Because we have
// non-distinct elements and so we may see multiple pairs of the same elements.
// The best that we can do here is..
// Whenever we find a pair of left side element and right side element, keep a track of no. of times both left side element and right side element repeats in the array.
// Multiply and that would be the no. of pairs that can be formed with those two elements. Add that to the count.
// This is one case where the element at p1 and p2 are unequal.
// Another case is when the elements at p1 and p2 are equal.
// In our eg, if A[p1] and A[p2]  are 4 and (4,4) gives a sum 8.
// We need to find out total no. of pairs with just 4.
// If no. of 4's in the array is equal to N and we have to select a pair i.e., two 4's, then the no. of such combinations we can have is NC2 i.e., N*(N - 1)/2.
// Here we have three 4's. Total no. of pairs with just 4's are 3*2/2 = 3.
// If this case exists, after getting the no. of combinations and adding it to count, we need not have to move p1 and p2.
// Our condition is to run the loop until p1 < p2. p2 has to move left to an element that's different than the element 4 or p1 has to move right to an element that's different than 4. In either case we violate the loop condition. So we can simply break out.

                if (A[p1] == A[p2]) {
                    long dupCount = p2 - p1 + 1;
                    count = count + (dupCount * (dupCount - 1) / 2);
                    break;
                }
                else {
                    int leftCount = 0;
                    int rightCount = 0;
                    int x = A[p1];
                    int y = A[p2];
                    while (A[p1] == x) {
                        leftCount++;
                        p1++;
                    }
                    while (A[p2] == y) {
                        rightCount++;
                        p2--;
                    }
                    count = count + ((long)leftCount * rightCount);
                }
            }
        }
        count %= mod;
        return (int)count;
    }
}
