package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_5_Intermediate_DSA_Strings;
/*
Problem Description
You are given a string A of size N.

Return the string A after reversing the string word by word.

NOTE:

A sequence of non-space characters constitutes a word.
Your reversed string should not contain leading or trailing spaces, even if it is present in the input string.
If there are multiple spaces between words, reduce them to a single space in the reversed string.


Problem Constraints
1 <= N <= 3 * 105



Input Format
The only argument given is string A.



Output Format
Return the string A after reversing the string word by word.



Example Input
Input 1:
A = "the sky is blue"
Input 2:
A = "this is ib"


Example Output
Output 1:
"blue is sky the"
Output 2:
"ib is this"


Example Explanation
Explanation 1:
We reverse the string word by word so the string becomes "blue is sky the".
Explanation 2:
We reverse the string word by word so the string becomes "ib is this".
 */
public class ReverseTheString {
    public static void main(String[] args) {
        ReverseTheString reverseTheString = new ReverseTheString();
       // String word ="the sky is blue";
        //String word = "cjaztsibp kw zxacowfkk l khry fmxeyg gmxqumysg wveh";
        String word =" bwroafq rfmy eimspekey w wnzjh qisjiabv ya hncn mazvb pfwlcsnkqz muiapt nnvwwx rp bsypbqu ymg bjwapykfil";
        System.out.println("Reversing the string word by word="+reverseTheString.reverseStirngWordByWord(word));
    }

    private String reverseStirngWordByWord(String word) {
        StringBuilder builder = new StringBuilder();
        final String[] str = word.split(" ");
        builder.append(str[str.length-1]);
        for(int i=str.length-2;i>=0;i--){
            builder.append(" ").append(str[i].trim());

        }
        return builder.toString().trim();
    }
}
