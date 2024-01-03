package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_1_Intermediate_DSA_Introduction_to_Problem_Solving;

/**
 Problem Description
 Given a number A. Return 1 if A is prime and return 0 if not.

 Note :
 The value of A can cross the range of Integer.


 Problem Constraints
 1 <= A <= 109


 Input Format
 The first argument is a single integer A.


 Output Format
 Return 1 if A is prime else return 0.


 Example Input
 Input 1:
 A = 5
 Input 2:

 A = 10


 Example Output
 Output 1:
 1
 Output 2:

 0


 Example Explanation
 Explanation 1:
 5 is a prime number.
 Explanation 2:

 10 is not a prime number.
 */
public class IsPrime {
    public static void main(String[] args) {

        System.out.println(isPrime(5));

    }
    public static boolean isPrime(int A) {

        if (bestFactorSolution(A) == 2)
            return true;

        return false;

    }


    public static int bestFactorSolution(int A) {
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
