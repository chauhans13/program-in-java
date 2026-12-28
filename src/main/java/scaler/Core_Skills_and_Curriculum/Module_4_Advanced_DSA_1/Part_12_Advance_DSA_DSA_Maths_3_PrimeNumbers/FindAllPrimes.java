package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_12_Advance_DSA_DSA_Maths_3_PrimeNumbers;

import java.util.ArrayList;
import java.util.Arrays;

/*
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
        FindAllPrimes primes = new FindAllPrimes();
        int a =49;
        System.out.println("Find all the primes="+ Arrays.toString(primes.findAllPrimesUsingSievaEratosthenosTheroem(a)));
    }

    private int[] findAllPrimesUsingSievaEratosthenosTheroem(int A) {

        boolean[] isPrime = new boolean[A + 1];
        int count = 0;
        for(int i=2;i<isPrime.length;i++){
                isPrime[i] = true;
                count++;
        }
        for(int i=2;i*i<=A;i++){
            if(isPrime[i]){
                for(int j=i*i;j<=A;j+=i){
                    if(isPrime[j]){
                        isPrime[j] = false;
                        count --;
                    }
                }
            }
        }
        // Store primes in an array
        int[] primeNumbers = new int[count];
        int index = 0;

        for (int i = 2; i <= A; i++) {
            if (isPrime[i]) {
                primeNumbers[index] = i;
                index++;
            }
        }

        return primeNumbers;
    }
    private Object[] findAllPrimesUsingFactor(int A) {
        ArrayList<Integer> arr = new ArrayList<>();
        int index = 0;
        for(int i=1;i<=A;i++){
            if(bestFactorSolution(i)==2){
                arr.add(i);
            }
        }
        return arr.toArray();
    }
    public int bestFactorSolution(int A) {
        int count = 0;
        int i;
        for(i=1; i*i<=A;i++){
            if(A % i == 0){
                int j = A/i;
                if(j == i){
                    count ++;
                }else{
                    count +=2;
                }
            }
        }
        return count;
    }
}
