package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_5_Advance_DSA_Hashing_1_Introduction;

import java.util.*;
import java.util.stream.Collectors;

/*
Count unique elements
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
You are given an array A of N integers. Return the count of elements with frequncy 1 in the given array.


Problem Constraints
1 <= N <= 105
1 <= A[i] <= 109


Input Format
First argument A is an array of integers.


Output Format
Return an integer.


Example Input
Input 1:
A = [3, 4, 3, 6, 6]
Input 2:
A = [3, 3, 3, 9, 0, 1, 0]


Example Output
Output 1:
1
Output 2:
2


Example Explanation
Explanation 1:
Only the element 4 has a frequency 1.
Explanation 2:
The elements 9 and 1 has a frequncy 1.
 */
public class CountUniqueElements {
    public static void main(String[] args) {
        CountUniqueElements query = new CountUniqueElements();
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 4, 3, 6, 6));
        // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 3, 3, 9, 0, 1, 0));

        System.out.println("Return unique element="+query.countDistinctElements(arr));
    }

    private int countDistinctElements(ArrayList<Integer> arr) {
        /*Map<Integer, Long> counts = arr.stream().collect(Collectors.groupingBy(i -> i, Collectors.counting()));
        Long uniqueCount = counts.entrySet().stream().filter(entry -> entry.getValue() == 1).count();
        return Integer.valueOf(Math.toIntExact(uniqueCount));*/
        Map<Integer,Integer> map = new HashMap<>();
        int frq =0;
        for(Integer n:arr){
            if(map.containsKey(n))
                map.put(n, map.get(n)+1);
            else
                map.put(n,1);
        }
        for(Map.Entry<Integer,Integer> m:map.entrySet()){
            if(m.getValue()==1)
                frq++;
        }
        return frq;
    }
}
