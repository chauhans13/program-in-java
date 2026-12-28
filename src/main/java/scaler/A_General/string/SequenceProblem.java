package scaler.A_General.string;

import java.util.HashMap;
import java.util.Map;

/*
  Sequence String
  - You are given string A and integer array B, each of size N. Each element in array denote the cost of
    corresponding character of A.
  - You have chose a subsequence of String A equal to String C, Such that cost is minimum. The cost of
    subsequence would be sum of cost of individual character chosen from A.

    Problem Constrains
    1 <= N, |C| <=1500
    1 <= B[i], <=1000000
    All string consist of lower case english alphabets

    Example:
       Question: 1
        A = "abbaba", B= {3,5,2,4,1,1}, C="ab"
        output: 4
       Question: 2
        A = "abc", B= {1, 2, 3}, C="bca"
        output: -1
 */
public class SequenceProblem {
    public static void main(String[] args) {
        String A = "abbaba";
        int [] B = {3,5,2,4,1,1};
        String C = "ab";
        System.out.println((-1*-1) % 20);
        System.out.println(findMinCost(A,B,C));
    }

    private static int findMinimumSum(String a, int[] b, String c) {
        int sum = 0;
        for(int i=0;i<a.length();i++){
            for(int j=i;j<c.length();j++){
                if(a.charAt(i) == c.charAt(j)){
                    sum = sum + b[i];
                }
            }
        }
        return sum;
    }

    public static int findMinCost(String A, int[] B, String C) {
        Map<Character, Integer> costMap = new HashMap<>();
        int n = A.length();

        for (int i = 0; i < n; i++) {
            costMap.put(A.charAt(i), B[i]);
        }

        int cost = 0;
        int i = 0, j = 0;

        while (i < C.length()) {
            char c = C.charAt(i);

            if (!costMap.containsKey(c)) {
                return -1; // Character not present in A
            }

            cost += costMap.get(c);
            i++;

            if (j < A.length() && A.charAt(j) == c) {
                j++;
            }
        }

        return cost;
    }

}
