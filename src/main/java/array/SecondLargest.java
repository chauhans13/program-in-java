package array;

import java.util.Arrays;

/*
    Find Second largest element in an array
    Input: arr[] = {12, 35, 1, 10, 34, 1}
    Output: The second largest element is 34.
    Explanation: The largest element of the array is 35 and the second largest element is 34

    Input: arr[] = {10, 5, 10}
    Output: The second largest element is 5.
    Explanation: The largest element of the array is 10 and the second largest element is 5

    Input: arr[] = {10, 10, 10}
    Output: The second largest does not exist.
    Explanation: Largest element of the array is 10 there is no second largest element
 */
public class SecondLargest {
    /*
        Function to print the second largest elements
        Time Complexity: O(n log n).
        Auxiliary space: O(1).
     */
    static void print2largest(int arr[], int arr_size) {
        int i, first, second;

        // There should be atleast two elements
        if (arr_size < 2) {
            System.out.printf(" Invalid Input ");
            return;
        }
       // Sort the array
        Arrays.sort(arr);
        // Start from second last element as the largest element is at last
        for (i = arr_size - 2; i >= 0; i--){
            // If the element is not equal to largest element
            if (arr[i] != arr[arr_size - 1]) {
                System.out.printf("The second largest element is %d\n", arr[i]);
                return;
            }
        }
        System.out.printf("There is no second largest element\n");
    }

    /*
    Function to print the second largest elements
    Time Complexity: O(n).
    Auxiliary space: O(1).
     */
    static void print2largestBetter(int arr[], int arr_size){
        int i, first, second;
        // There should be atleast two elements
        if (arr_size < 2){
            System.out.printf(" Invalid Input ");
            return;
        }
        int largest = second = Integer.MIN_VALUE;
        // Find the largest element
        for(i = 0; i < arr_size; i++){
            largest = Math.max(largest, arr[i]);
        }
        // Find the second largest element
        for(i = 0; i < arr_size; i++){
            if (arr[i] != largest)
                second = Math.max(second, arr[i]);
        }
        if (second == Integer.MIN_VALUE)
            System.out.printf("There is no second largest element\n");
        else
            System.out.printf("The second largest element is %d\n", second);
    }

    /* Function to print the second largest
    elements */
    public static void print2largestBetter2(int arr[], int arr_size){
        int i, first, second;
        /* There should be atleast two elements */
        if (arr_size < 2) {
            System.out.print(" Invalid Input ");
            return;
        }
        first = second = Integer.MIN_VALUE;
        for (i = 0; i < arr_size; i++) {
            /* If current element is smaller than
            first then update both first and second */
            if (arr[i] > first) {
                second = first;
                first = arr[i];
            }
            /* If arr[i] is in between first and  second then update second  */
            else if (arr[i] > second && arr[i] != first)
                second = arr[i];
        }
        if (second == Integer.MIN_VALUE)
            System.out.print("There is no second largest element\n");
        else
            System.out.print("The second largest element is " + second);
    }
    // Driver code
    public static void main(String[] args) {
        int arr[] = {12, 35, 1, 10, 34, 1};
        int n = arr.length;
        print2largest(arr, n);
        print2largestBetter(arr, n);
        print2largestBetter2(arr, n);
    }
}
