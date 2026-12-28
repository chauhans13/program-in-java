package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_2_Advance_DSA_3_Maths_Prime_Numbers;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. Find All Primes
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an integer A. Find the list of all prime numbers in the range [1, A].


Problem Constraints

1 <= A <= 106



Input Format

Only argument A is an integer.



Output Format

Return a sorted array of prime number in the range [1, A].



Example Input

Input 1:
A = 7
Input 2:
A = 12


Example Output

Output 1:
[2, 3, 5, 7]
Output 2:
[2, 3, 5, 7, 11]


Example Explanation

For Input 1:
The prime numbers from 1 to 7 are 2, 3, 5 and 7.
For Input 2:
The prime numbers from 1 to 12 are 2, 3, 5, 7 and 11.
 */
public class FindAllPrimes {
    public static void main(String[] args) {
        FindAllPrimes findAllPrimes = new FindAllPrimes();
        int input =13;
        System.out.println("Return a sorted array of prime number in the range [1, A]="+ Arrays.toString(findAllPrimes.findAllPrimes(input)));
    }

    private Object[] findAllPrimes(int input) {
        boolean[] isPrime = new boolean[input+1];
        ArrayList<Integer> prims = new ArrayList<>();
        for(int i=2;i<isPrime.length;i++){
            isPrime[i] = true;
        }

        for(int i =2;i*i<=input;i++){
           if(isPrime[i] == true){
                for (int j = i*i; j <= input; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        for(int i=2;i<=input;i++){
            if(isPrime[i] == true)
                prims.add(i);
        }
        return prims.toArray();
    }
}
