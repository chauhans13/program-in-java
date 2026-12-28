package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_1_Advance_DSA_3_Heaps_Introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/*
Q3. Minimum largest element
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an array A of N numbers, you have to perform B operations. In each operation, you have to pick any one of the N elements and add the original value(value stored at the index before we did any operations) to its current value. You can choose any of the N elements in each operation.







Perform B operations in such a way that the largest element of the modified array(after B operations) is minimized.
Find the minimum possible largest element after B operations.









Problem Constraints

1 <= N <= 104
0 <= B <= 104
1 <= A[i] <= 104



Input Format

The first argument is an integer array A.
The second argument is an integer B.



Output Format

Return an integer denoting the minimum possible largest element after B operations.



Example Input

Input 1:

 A = [1, 2, 3, 4]
 B = 3
Input 2:

 A = [5, 1, 4, 2]
 B = 5


Example Output

Output 1:

 4
Output 2:

 5


Example Explanation

Explanation 1:

 Apply operation on element at index 0, the array would change to [2, 2, 3, 4]
 Apply operation on element at index 0, the array would change to [3, 2, 3, 4]
 Apply operation on element at index 0, the array would change to [4, 2, 3, 4]
 Minimum possible largest element after 3 operations is 4.
Explanation 2:

 Apply operation on element at index 1, the array would change to [5, 2, 4, 2]
 Apply operation on element at index 1, the array would change to [5, 3, 4, 2]
 Apply operation on element at index 1, the array would change to [5, 4, 4, 2]
 Apply operation on element at index 1, the array would change to [5, 5, 4, 2]
 Apply operation on element at index 3, the array would change to [5, 5, 4, 4]
 Minimum possible largest element after 5 operations is 5.
 */
class Pair{
    int value;
    int index;
    Pair(int value, int index){
        this.value = value;
        this.index = index;
    }
}
public class MinimumLargestElement {
    public static void main(String[] args) {
        MinimumLargestElement element = new MinimumLargestElement();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        int operation = 3;
        System.out.println("Return an integer denoting the minimum possible largest element after B operations.");
        System.out.println(element.minimumPossibleLargestElement(arr,operation));


    }


    private int minimumPossibleLargestElement(ArrayList<Integer> arr, int operation) {
        int minimumElement = Integer.MIN_VALUE;
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.value));
        ArrayList<Integer> currentState = (ArrayList<Integer>) arr.clone();
        for(int i=0;i<arr.size();i++){
            pq.add(new Pair(arr.get(i)*2,i));
        }
        while(operation>0){
            if (pq.isEmpty()) return -1;
            Pair pair = pq.poll();
            currentState.set(pair.index, currentState.get(pair.index) + arr.get(pair.index));
            pq.add(new Pair(currentState.get(pair.index) + arr.get(pair.index),pair.index));
            operation --;
        }
        for(int i=0;i<currentState.size();i++){
            minimumElement = Math.max(minimumElement,currentState.get(i));
        }
        return minimumElement;

    }


}
