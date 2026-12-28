package leetcode.easy;

import java.util.*;
import java.util.stream.Collectors;

/*
Given two arrays of strings list1 and list2, find the common strings with the least index sum.

A common string is a string that appeared in both list1 and list2.

A common string with the least index sum is a common string such that if it appeared at list1[i] and list2[j] then i + j should be the minimum value among all the other common strings.

Return all the common strings with the least index sum. Return the answer in any order.



Example 1:

Input: list1 = ["Shogun","Tapioca Express","Burger King","KFC"], list2 = ["Piatti","The Grill at Torrey Pines","Hungry Hunter Steakhouse","Shogun"]
Output: ["Shogun"]
Explanation: The only common string is "Shogun".
Example 2:

Input: list1 = ["Shogun","Tapioca Express","Burger King","KFC"], list2 = ["KFC","Shogun","Burger King"]
Output: ["Shogun"]
Explanation: The common string with the least index sum is "Shogun" with index sum = (0 + 1) = 1.
Example 3:

Input: list1 = ["happy","sad","good"], list2 = ["sad","happy","good"]
Output: ["sad","happy"]
Explanation: There are three common strings:
"happy" with index sum = (0 + 1) = 1.
"sad" with index sum = (1 + 0) = 1.
"good" with index sum = (2 + 2) = 4.
The strings with the least index sum are "sad" and "happy".


Constraints:

1 <= list1.length, list2.length <= 1000
1 <= list1[i].length, list2[i].length <= 30
list1[i] and list2[i] consist of spaces ' ' and English letters.
All the strings of list1 are unique.
All the strings of list2 are unique.
There is at least a common string between list1 and list2.
 */
public class MinimumIndexSumOfTwoList {
    public static void main(String[] args) {
        //Example 1:
       // Output: ["Shogun"]
      //  Explanation: The only common string is "Shogun"
        /*String[] list1 = {"Shogun","Tapioca Express","Burger King","KFC"};
        String[] list2 = {"Piatti","The Grill at Torrey Pines","Hungry Hunter Steakhouse","Shogun"};*/

       // Example 2:
        // Input:
       /* String[] list1 = {"Shogun","Tapioca Express","Burger King","KFC"};
        String[] list2 = {"KFC","Shogun","Burger King"};*/

        //Output: ["Shogun"]
        //Explanation: The common string with the least index sum is "Shogun" with index sum = (0 + 1) = 1.
       // Example 3:
        //Input:
       /* String[] list1 = {"happy","sad","good"};
        String[] list2 = {"sad","happy","good"};*/

       // Output: ["sad","happy"]
        //Explanation: There are three common strings:
        //"happy" with index sum = (0 + 1) = 1.
        //"sad" with index sum = (1 + 0) = 1.
       // "good" with index sum = (2 + 2) = 4.
       // The strings with the least index sum are "sad" and "happy".


        String[] list1 = {"Shogun","Piatti","Tapioca Express","Burger King","KFC"};
        String[] list2 = {"Piatti","The Grill at Torrey Pines","Hungry Hunter Steakhouse","Shogun"};
       // output=["Piatti"]
        String[] result = new MinimumIndexSumOfTwoList().findTheCommonStringsWithTheLeastIndexSum(list1,list2);
        System.out.println("find the common strings with the least index sum==="+Arrays.toString(result));
    }

    private String[] findTheCommonStringsWithTheLeastIndexSum(String[] list1, String[] list2) {
        HashMap < Integer, List < String >> map = new HashMap < > ();
        for (int i = 0; i < list1.length; i++) {
            for (int j = 0; j < list2.length; j++) {
                if (list1[i].equals(list2[j])) {
                    if (!map.containsKey(i + j))
                        map.put(i + j, new ArrayList < String > ());
                    map.get(i + j).add(list1[i]);
                }
            }
        }
        int min_index_sum = Integer.MAX_VALUE;
        for (int key: map.keySet())
            min_index_sum = Math.min(min_index_sum, key);
        String[] res = new String[map.get(min_index_sum).size()];
        return map.get(min_index_sum).toArray(res);
    }
}
