package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_1_Intermediate_DSA_Introduction_to_Problem_Solving;

/*
Problem Description
You will be given an integer n. You need to return the count of prime numbers less than or equal to n.


Problem Constraints
0 <= n <= 10^3


Input Format
Single input parameter n in function.


Output Format
Return the count of prime numbers less than or equal to n.


Example Input
Input 1:
19
Input 2:
1


Example Output
Output 1:
8
Output 2:
0


Example Explanation
Explanation 1:
Primes <= 19 are 2, 3, 5, 7, 11, 13, 17, 19
Explanation 2:
There are no primes <= 1
 */
public class CountPrimes {

    public static void main(String[] args) {
        System.out.println(CountPrimesSolution(19));
    }

    private static int CountPrimesSolution(int A) {

        int count = 0;
        for(int i=1; i<=A; i++){
            if(factorCount(i) == 2){
                count++;
            }
        }
        return count;
    }

    private static int factorCount(int N) {
        int count = 0;
        int i;
        for(i=1; i*i<=N;i++){
            if(N % i == 0){
                int j = N/i;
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
