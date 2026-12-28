package scaler.Core_Skills_and_Curriculum.Module_5_Advanced_DSA_2.Part_5_Advance_DSA_Hashing_1_Introduction;

import java.util.*;

/*
Common Elements
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given two integer arrays, A and B of size N and M, respectively. Your task is to find all the common elements in both the array.

NOTE:

Each element in the result should appear as many times as it appears in both arrays.
The result can be in any order.


Problem Constraints
1 <= N, M <= 105

1 <= A[i] <= 109



Input Format
First argument is an integer array A of size N.

Second argument is an integer array B of size M.



Output Format
Return an integer array denoting the common elements.



Example Input
Input 1:

 A = [1, 2, 2, 1]
 B = [2, 3, 1, 2]
Input 2:

 A = [2, 1, 4, 10]
 B = [3, 6, 2, 10, 10]


Example Output
Output 1:

 [1, 2, 2]
Output 2:

 [2, 10]


Example Explanation
Explanation 1:

 Elements (1, 2, 2) appears in both the array. Note 2 appears twice in both the array.
Explantion 2:

 Elements (2, 10) appears in both the array.
 */
public class CommonElements {
    public static void main(String[] args) {
        CommonElements query = new CommonElements();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 5, 9, 2, 8));
        ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(3, 2));

        System.out.println("Return distinct element="+query.findCommonElements(arr,arr1));
    }

    private ArrayList<Integer> findCommonElements(ArrayList<Integer> arr,ArrayList<Integer> arr1) {

        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        ArrayList<Integer> commonElements= new ArrayList<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : arr1) {
            if (map.containsKey(num) && map.get(num) > 0) {
                commonElements.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        return commonElements;
    }
}
