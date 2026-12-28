package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_6_Intermediate_DSA_Interview_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Problem Description
Given an array of size N, find the majority element. The majority element is the element that appears more than floor(n/2) times.
You may assume that the array is non-empty and the majority element always exists in the array.



Problem Constraints
1 <= N <= 5*105
1 <= num[i] <= 109


Input Format
Only argument is an integer array.


Output Format
Return an integer.


Example Input
Input 1:
[2, 1, 2]
Input 2:
[1, 1, 1]


Example Output
Input 1:
2
Input 2:
1


Example Explanation
For Input 1:
2 occurs 2 times which is greater than 3/2.
For Input 2:
 1 is the only element in the array, so it is majority
 */
public class MajorityElement {
    public static void main(String[] args) {
        MajorityElement majorityElement = new MajorityElement();
        //output 2
        //List<Integer> arr = new ArrayList<>(Arrays.asList(2, 1, 2));
        //output 1
        List<Integer> arr = new ArrayList<>(Arrays.asList(1, 1, 1));
        System.out.println("The majority element is the element that appears more than floor(n/2) times="+majorityElement.majorityElement(arr));
    }

    private int majorityElement(List<Integer> arr) {
        int count =1;
        int condidate = arr.get(0);
        for(int i=1;i<arr.size();i++){
            if(count == 0){
                condidate = arr.get(i);
                count = 1;
            }else
            count += condidate == arr.get(i)?1:-1;
        }
      // verifed the condidate majaority
        count =0;
        for(int i=0;i<arr.size();i++){
            if(condidate == arr.get(i)){
                count ++;
            }
        }

        return count> arr.size()/2?condidate:-1;
    }
}
