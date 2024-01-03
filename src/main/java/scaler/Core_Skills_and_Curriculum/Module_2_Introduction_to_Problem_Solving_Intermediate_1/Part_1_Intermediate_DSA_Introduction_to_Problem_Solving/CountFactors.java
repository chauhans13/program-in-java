package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_1_Intermediate_DSA_Introduction_to_Problem_Solving;

/*
Problem Description
Given an integer A, you need to find the count of it's factors.

Factor of a number is the number which divides it perfectly leaving no remainder.

Example : 1, 2, 3, 6 are factors of 6
Problem Constraints
1 <= A <= 109


Input Format
First and only argument is an integer A.


Output Format
Return the count of factors of A.


Example Input
Input 1:
5
Input 2:
10


Example Output
Output 1:
2
Output 2:
4


Example Explanation
Explanation 1:
Factors of 5 are 1 and 5.
Explanation 2:
Factors of 10 are 1, 2, 5 and 10.
 */

public class CountFactors {
    public static void main(String[] args) {

       /* System.out.println(normalFactorSolution(5));
        System.out.println(bestFactorSolution(5));*/
        //System.out.println(power(2,3,3));
        //System.out.println(power(3,3,1));
       // System.out.println(power(-1,1,20));
        //System.out.println(power(-1,2,20));
        System.out.println(power(71045970,41535484,64735492));
    }
    public static int normalFactorSolution(int A) {
        int count = 1;
        int i;
        for(i=1; i<A;i++){
            if(A % i == 0){
                count ++;
            }
        }
        return count;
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

    public static int power(int A, int B, int C) {

       /* if(A< 0)
            return C-1;*/
        int ans =  (int) (Math.pow(A,B) % C);

        return ans;
    }
}
