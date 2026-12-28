package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_12_Advance_DSA_DSA_Maths_3_PrimeNumbers;

import java.util.Arrays;

/*
Q4. Prime Sum
Unsolved
feature icon
Get your doubts resolved blazing fast with Chat GPT Help
Check Chat GPT
feature icon
Using hints is now penalty free
Use Hint
Problem Description
Given an even number A ( greater than 2 ), return two prime numbers whose sum will be equal to the given number.

If there is more than one solution possible, return the lexicographically smaller solution.

If [a, b] is one solution with a <= b, and [c,d] is another solution with c <= d, then
[a, b] < [c, d], If a < c OR a==c AND b < d.
NOTE: A solution will always exist. Read Goldbach's conjecture.



Problem Constraints
4 <= A <= 2*107



Input Format
First and only argument of input is an even number A.



Output Format
Return a integer array of size 2 containing primes whose sum will be equal to given number.



Example Input
 4


Example Output
 [2, 2]

 */
public class PrimeSum {
    public static void main(String[] args) {
        PrimeSum sum = new PrimeSum();
        int A= 4;
        System.out.println("Return a integer array of size 2 containing primes whose sum will be equal to given number.="+ Arrays.toString(sum.primeSum(A)));
    }

    private int[] primeSum(int A) {
        boolean[] isPrime = new boolean[A+1];
        int count=0;
        for(long i=2;i<=A;i++) {
            isPrime[(int)i]=true;
            count++;
        }
        for(long i=2;i<=A;i++){
            if(isPrime[(int)i]){
                for(long j=i*i;j<=A;j=j+i){
                    if(isPrime[(int)j]){
                        isPrime[(int)j]=false;
                        count--;
                    }
                }
            }
        }
        int[] primeNumbers = new int[count];
        int index = 0;
         for (long i = 2; i <= A; i++) {
            if (isPrime[(int)i]) {
                primeNumbers[index++] = (int)i;
            }
        }
        //print sum of prime
        int sum[] = new int[2];
        for (int i = 0; i <A; i++) {
            if (isPrime[A - primeNumbers[i]]) {
                sum[0] = primeNumbers[i];
                sum[1] = A - primeNumbers[i];
                break;
            }
        }

        return sum;
    }
}
