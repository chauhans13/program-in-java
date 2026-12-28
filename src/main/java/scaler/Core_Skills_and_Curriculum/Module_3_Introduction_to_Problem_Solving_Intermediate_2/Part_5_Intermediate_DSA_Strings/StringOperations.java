package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_5_Intermediate_DSA_Strings;

/*
Problem Description
Akash likes playing with strings. One day he thought of applying following operations on the string in the given order:

Concatenate the string with itself.
Delete all the uppercase letters.
Replace each vowel with '#'.
You are given a string A of size N consisting of lowercase and uppercase alphabets. Return the resultant string after applying the above operations.

NOTE: 'a' , 'e' , 'i' , 'o' , 'u' are defined as vowels.



Problem Constraints
1<=N<=100000


Input Format
First argument is a string A of size N.



Output Format
Return the resultant string.



Example Input
Input 1:
A="aeiOUz"
Input 2:
A="AbcaZeoB"


Example Output
Output 1:
"###z###z"
Output 2:
"bc###bc###"


Example Explanation
Explanatino 1:
First concatenate the string with itself so string A becomes "aeiOUzaeiOUz".
Delete all the uppercase letters so string A becomes "aeizaeiz".
Now replace vowel with '#', A becomes "###z###z".
Explanatino 2:
First concatenate the string with itself so string A becomes "AbcaZeoBAbcaZeoB".
Delete all the uppercase letters so string A becomes "bcaeobcaeo".
Now replace vowel with '#', A becomes "bc###bc###".
 */
public class StringOperations {
    public static void main(String[] args) {
        /*Concatenate the string with itself.
        Delete all the uppercase letters.
        Replace each vowel with '#'.*/
        StringOperations operations = new StringOperations();
        //output ###z###z
       String str = "aeiOUz";
        //output bc###bc###
        //String str = "AbcaZeoB";
        //output rvscsy#fz#k#vrvscsy#fz#k#v
        //String str ="GrNvsMcsyQEiEfzikav";
        System.out.println("Return the resultant string after applying the above operations="+operations.performOperation(str));
    }

    private String performOperation(String str) {
        String concatedString = str+str;
        StringBuilder resultString = new StringBuilder();
        for(int i=0; i<concatedString.length(); i++){
            char ch = concatedString.charAt(i);
            //delete the Uppercase letters
            if(ch >= 'A' && ch <= 'Z') {
            } else if(ch =='a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                resultString.append('#');
            } else if(ch >= 'a' && ch <= 'z'){
                resultString.append(ch);
            }
        }
        return resultString.toString();
    }
}
