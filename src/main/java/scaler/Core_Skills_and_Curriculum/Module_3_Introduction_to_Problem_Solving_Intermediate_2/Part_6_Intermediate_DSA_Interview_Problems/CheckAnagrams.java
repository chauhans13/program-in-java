package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_6_Intermediate_DSA_Interview_Problems;

/*
Problem Description
You are given two lowercase strings A and B each of length N. Return 1 if they are anagrams to each other and 0 if not.

Note : Two strings A and B are called anagrams to each other if A can be formed after rearranging the letters of B.


Problem Constraints
1 <= N <= 105
A and B are lowercase strings


Input Format
Both arguments A and B are a string.


Output Format
Return 1 if they are anagrams and 0 if not


Example Input
Input 1:
A = "cat"
B = "bat"
Input 2:
A = "secure"
B = "rescue"


Example Output
Output 1:
0
Output 2:
1


Example Explanation
For Input 1:
The words cannot be rearranged to form the same word. So, they are not anagrams.
For Input 2:
They are an anagram.
 */
public class CheckAnagrams {
    public static void main(String[] args) {
        CheckAnagrams anagrams = new CheckAnagrams();
       // String A = "cat";
       // String B = "bat";
        String A = "secure";
        String B = "rescue";
        System.out.println(""+anagrams.CheckAnagrams(A,B));
    }

    private int CheckAnagrams(String A, String B) {

        int sum1=0;
        int sum2=0;
        for(int i=0;i<A.length();i++){
            sum1+=A.charAt(i);
            sum2+=B.charAt(i);
        }
        if(sum1==sum2)
            return 1;
        return 0;
    }
}
