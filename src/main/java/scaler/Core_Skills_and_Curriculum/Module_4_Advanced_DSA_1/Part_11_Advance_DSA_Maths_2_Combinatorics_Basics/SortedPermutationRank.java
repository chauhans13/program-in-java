package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_11_Advance_DSA_Maths_2_Combinatorics_Basics;

/*
Q2. Sorted Permutation Rank
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given a string A. Find the rank of the string amongst its permutations sorted lexicographically.
Assume that no characters are repeated.

Note: The answer might not fit in an integer, so return your answer % 1000003



Problem Constraints
1 <= |A| <= 1000



Input Format
First argument is a string A.



Output Format
Return an integer denoting the rank of the given string.



Example Input
Input 1:

A = "acb"
Input 2:

A = "a"


Example Output
Output 1:

2
Output 2:

1


Example Explanation
Explanation 1:

Given A = "acb".
The order permutations with letters 'a', 'c', and 'b' :
abc
acb
bac
bca
cab
cba
So, the rank of A is 2.
Explanation 2:

Given A = "a".
Rank is clearly 1.
 */
public class SortedPermutationRank {
    public static void main(String[] args) {
        SortedPermutationRank permutationRank = new SortedPermutationRank();
        String S = "abc";
        System.out.println("Return an integer denoting the rank of the given string="+permutationRank.findRank(S));
    }

    /*
    The question asks us to return the rank of the current string when its characters are sorted lexicographically,
    in other words, it asks us how many arrangements of the letters come before this particular arrangement (given that the letters do not repeat themselves)

    So we have to think of all possible strings/arrangements that come before the given string and return + 1 since we are asked for rank.
    This exact approach is applied below :
    Where we consider every character  (curr = s[i]) and leave that character out and from the remaining string see how many other characters
    can come before the curr
    to consider all possible arrangements of these we have to multiply the (no. of characters before curr ) * (n-i-1)!
    we take care of overflow by putting % at every step and lastly add 1 to the ans and take mod again .
     */

    public int findRank(String A) {
        int ans =0;
        int mod = 1000003;
        int n = A.length();
        for(int i = 0; i < n-1; i++){
            int cnt = 0;
            for(int j = i+1; j < n; j++){
                if(A.charAt(i) > A.charAt(j)) cnt++;
            }
            ans += (cnt * fact(n-i-1))%mod;
        }
        return (ans+1 )%mod;

    }
    public int fact(int n) {
        int mod = 1000003;
        if (n == 0 || n == 1) {
            return 1;
        }
        return (n * fact(n-1))%mod;
    }
}
