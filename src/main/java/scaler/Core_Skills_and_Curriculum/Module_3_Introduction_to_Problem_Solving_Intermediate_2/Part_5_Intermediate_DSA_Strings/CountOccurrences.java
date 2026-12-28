package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_5_Intermediate_DSA_Strings;
/*
Problem Description
Find the number of occurrences of bob in string A consisting of lowercase English alphabets.



Problem Constraints
1 <= |A| <= 1000


Input Format
The first and only argument contains the string A, consisting of lowercase English alphabets.


Output Format
Return an integer containing the answer.


Example Input
Input 1:

  "abobc"
Input 2:

  "bobob"


Example Output
Output 1:

  1
Output 2:

  2


Example Explanation
Explanation 1:

  The only occurrence is at second position.
Explanation 2:

  Bob occures at first and third position.
 */
public class CountOccurrences {
    public static void main(String[] args) {
        CountOccurrences occurrences = new CountOccurrences();
        //output 1
        String str ="abobc";
        //output 2
       // String str ="bobob";
        System.out.println("Find the number of occurrences of bob in string A consisting of lowercase English alphabets"+occurrences.countOccurrences(str,"bob"));

    }

    private int countOccurrences(String str, String bob) {
        int count =0;
        for (int i = 0; i <= str.length() - 3; i++) {
            if (str.substring(i, i + 3).equals("bob")) {
                count++;
            }
        }

        return count;
    }
}
