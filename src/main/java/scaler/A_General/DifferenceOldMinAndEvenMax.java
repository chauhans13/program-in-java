package scaler.A_General;

import java.util.ArrayList;
import java.util.Arrays;

public class DifferenceOldMinAndEvenMax {
    public static void main(String[] args) {
        DifferenceOldMinAndEvenMax diff = new DifferenceOldMinAndEvenMax();
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0,2,9)); // output -7
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-98,54,-52,15,23,-97,12,-64,52,85)); // output 151
        System.out.println("DifferenceOldMinAndEvenMax="+diff.differenceOldMinAndEvenMax(arr));
    }

    private int differenceOldMinAndEvenMax(ArrayList<Integer> arr) {
        int diff = 0;
        int MIN = Integer.MAX_VALUE;
        int MAX = Integer.MIN_VALUE;
        for(int i=0;i<arr.size();i++){
            if((arr.get(i) % 2 == 0) && arr.get(i)>MAX)
                MAX = arr.get(i);
            else if(arr.get(i) % 2 != 0 &&arr.get(i)<MIN)
                MIN = arr.get(i);
        }
        diff = MAX - MIN;
        return diff;
    }

    public int solve(ArrayList<Integer> arr, int B) {
        // Just write your code below to complete the function. Required input is available to you as the function arguments.
        // Do not print the result or any output. Just return the result via this function.
        int count =0;
        for(int i=0;i<arr.size();i++){
            for(int j=i+1;j<arr.size();j++){
                if(arr.get(i) + arr.get(j) == B)
                    count ++;
            }
        }
        return count;
    }

    // Do not write code to include libraries, main() function or accept any input from the console.
    // Initialization code is already written and hidden from you. Do not write code for it again.
    public int solve(ArrayList<Integer> arr) {
        // Just write your code below to complete the function. Required input is available to you as the function arguments.
        // Do not print the result or any output. Just return the result via this function.
        int count =1;
        for(int i=0;i<arr.size();i++){
            int sum =0;
            for(int j=i;j<arr.size();j++){
                sum +=arr.get(j);
                if(sum ==0)
                    return 1;
            }
        }
        return 0;
    }
}
