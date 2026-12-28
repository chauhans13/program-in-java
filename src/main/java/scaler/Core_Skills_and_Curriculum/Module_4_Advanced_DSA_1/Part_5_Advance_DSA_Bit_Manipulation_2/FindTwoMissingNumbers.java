package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_5_Advance_DSA_Bit_Manipulation_2;

import java.util.ArrayList;

/*
Problem Description
Given an array A of length N where all the elements are distinct and are in the range [1, N+2].

Two numbers from the range [1, N+2] are missing from the array A. Find the two missing numbers.



Problem Constraints
1 <= N <= 105

1 <= A[i] <= N+2

The elements of array A are distinct



Input Format
Only argument A is an array of integers



Output Format
Return a sorted array of size 2 denoting the missing elements.



Example Input
Input 1:
A = [3, 2, 4]
Input 2:
A = [5, 1, 3, 6]


Example Output
Output 1:
[1, 5]
Output 2:
[2, 4]


Example Explanation
For Input 1:
The missing numbers are 1 and 5.
For Input 2:
The missing numbers are 2 and 4.
 */
public class FindTwoMissingNumbers {
    public static void main(String[] args) {
        FindTwoMissingNumbers missingNumbers = new FindTwoMissingNumbers();
        int[] arr = {3, 2, 4};

        System.out.println(" Find the two missing numbers="+missingNumbers.findTowMissingNumber(arr));

    }

    private int[] findTowMissingNumber(int[] arr) {
        int temp = 0;
        for(int i=0; i<arr.length; i++){
            temp = temp ^ arr[i];
        }
        for(int i=1; i<=arr.length+2; i++){
            temp = temp ^ i;
        }
        int pos = 0;
        for(int i=0; i<32; i++){
            if((temp & (1<<i)) != 0){
                pos = i;
                break;
            }
        }
        int oneGroup = 0;
        int zeroGroup = 0;
        for(int i : arr){
            if((i & (1<<pos)) != 0){
                oneGroup = oneGroup ^ i;
            }
            else{
                zeroGroup = zeroGroup ^ i;
            }
        }
        for(int i = 1; i<=arr.length+2; i++ ){
            if((i & (1<<pos)) != 0){
                oneGroup = oneGroup ^ i;
            }
            else{
                zeroGroup = zeroGroup ^ i;
            }
        }

        int[] ans = new int[2];

        if(oneGroup < zeroGroup){
            ans[0]=oneGroup;
            ans[1]=zeroGroup;
        }
        else{
            ans[0]=zeroGroup;
            ans[1]=oneGroup;
        }

        return ans;
    }

    public ArrayList<Integer> solve(ArrayList<Integer> A) {


        // ***************** 1. APPROACH - Modified Finding first missing +ve element *************************
        // ***************** Marking the element as -ve to mark its presence          *************************

        // ArrayList<Integer> ans = new ArrayList<>();

        // boolean flag = false;
        // for(int i = 0; i<A.size(); i++){    // Loop to check if size + 1 element is present in Array just so that
        //                                     // If size+1 is present just return size,size+2;
        //     if(A.get(i) == A.size()+1){
        //         flag = true;
        //         break;
        //     }
        // }

        // for(int i=0; i<A.size(); i++){
        //     int ele = (Math.abs(A.get(i))) - 1 ;
        //     if( ele >= 0 && ele < A.size()){       // If element is in range then mark it as -ve
        //         A.set(ele, A.get(ele) * -1);       // Setting the element to -ve to mark its presence in the index
        //     }
        // }

        // for(int i=0; i<A.size(); i++){
        //     if(A.get(i) > 0){                      // If element is non negative it represents, that particular index is not present
        //         ans.add(i+1);
        //     }
        //     if(ans.size() == 2){                   // If size > 2 just return the array;
        //         break;
        //     }
        // }

        // if(ans.size() < 1){
        //     ans.add(A.size()+1);                   // If arr size is 0 depicts that no element is present in the array
        //     ans.add(A.size()+2);
        // }
        // else if(ans.size() < 2){                   // If arr size is 1, if size+1 element is not present just add size + 1
        //     if(flag == false)
        //     ans.add(A.size()+1);
        //     else{                                  // If arr size is 1, if size+1 element is already present just add size + 2
        //         ans.add(A.size()+2);
        //     }
        // }

        // return ans;


        // *********************** 2. APPROACH XOR Property. ***************************
        // XOR of elements in array, manipulate XOR in other loop 1 to N+2.
        // Now XOR performed in both above loops will have result of XOR of 2 Unique numbers. X1 ^ X2 = XOR
        // where X1 and X2 is the missing number.

        int temp = 0;
        for(int i=0; i<A.size(); i++){   // First XOR loop of all array elements
            temp = temp ^ A.get(i);
        }

        for(int i=1; i<=A.size()+2; i++){ // Second loop to XOR from 1 to N+2
            temp = temp ^ i;
        }

        int pos = 0;
        for(int i=0; i<32; i++){          // To find the recent set bit position
            if((temp & (1<<i)) != 0){
                pos = i;
                break;
            }
        }

        int oneGroup = 0;
        int zeroGroup = 0;

        for(int i : A){
            if((i & (1<<pos)) != 0){         // Performing XOR on set bit position for all array elements
                oneGroup = oneGroup ^ i;
            }
            else{
                zeroGroup = zeroGroup ^ i;
            }
        }

        for(int i = 1; i<=A.size()+2; i++ ){
            if((i & (1<<pos)) != 0){       // Performing XOR on set bit position from 1 to N+2
                oneGroup = oneGroup ^ i;
            }
            else{
                zeroGroup = zeroGroup ^ i;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        if(oneGroup < zeroGroup){
            ans.add(oneGroup);
            ans.add(zeroGroup);
        }
        else{
            ans.add(zeroGroup);
            ans.add(oneGroup);
        }

        return ans;
    }
}
