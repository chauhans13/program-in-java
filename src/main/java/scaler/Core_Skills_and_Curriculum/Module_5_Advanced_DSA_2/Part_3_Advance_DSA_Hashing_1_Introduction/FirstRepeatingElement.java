package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_5_Advance_DSA_Hashing_1_Introduction;

import java.util.*;

/*
Q3. First Repeating element
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given an integer array A of size N, find the first repeating element in it.

We need to find the element that occurs more than once and whose index of the first occurrence is the smallest.

If there is no repeating element, return -1.



Problem Constraints
1 <= N <= 105

1 <= A[i] <= 109



Input Format
The first and only argument is an integer array A of size N.



Output Format
Return an integer denoting the first repeating element.



Example Input
Input 1:

 A = [10, 5, 3, 4, 3, 5, 6]
Input 2:

 A = [6, 10, 5, 4, 9, 120]


Example Output
Output 1:

 5
Output 2:

 -1


Example Explanation
Explanation 1:

 5 is the first element that repeats
Explanation 2:

 There is no repeating element, output -1
 */
public class FirstRepeatingElement {

    public static void main(String[] args) {
        FirstRepeatingElement query = new FirstRepeatingElement();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(10, 5, 3, 4, 3, 5, 6));
       //  ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(6, 10, 5, 4, 9, 120));

        System.out.println("Return distinct element="+query.findFristRepeatElements(arr));
    }

    private int findFristRepeatElements(ArrayList<Integer> arr) {
        Map<Integer,Integer> map = new LinkedHashMap();
        for(Integer n:arr){
            if(map.containsKey(n))
                map.put(n, map.get(n)+1);
            else
                map.put(n,1);
        }
        for(Map.Entry<Integer,Integer> m: map.entrySet()){
            if(m.getValue()>1){
               return m.getKey();
            }
        }
        return -1;
    }
}
