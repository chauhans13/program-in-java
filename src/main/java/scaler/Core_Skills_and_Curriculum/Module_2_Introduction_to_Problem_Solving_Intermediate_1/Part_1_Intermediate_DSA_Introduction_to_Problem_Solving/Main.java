package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_1_Intermediate_DSA_Introduction_to_Problem_Solving;

public class Main {
    public static void main(String[] args) {
        int base = -1;
        int exponent = 2;
        int modulus = 20;

        int result = pow(base, exponent, modulus);
        System.out.println("Result of (" + base + "^" + exponent + ") % " + modulus + " = " + result);
    }

    public static int pow(int A, int B, int C) {
        // Just write your code below to complete the function. Required input is available to you as the function arguments.
        // Do not print the result or any output. Just return the result via this function.
        int result = 1;
        if(A == 0) return 0;
        if(B <= 0 )  return 1;
        if(C <= 1) return 0;
        while(B>0){
            result *= A;
            B--;
        }
        if(A % C > 0)
            return (A % C);
        if(A<0)
            return C-1;
        return 0 ;

    }
    public static int powerMod(int base, int exponent, int modulus) {
        int result = 1;
        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result = (result * base) % modulus;
            }
            exponent /= 2;
            base = (base * base) % modulus;
        }
        return result;
    }
}
