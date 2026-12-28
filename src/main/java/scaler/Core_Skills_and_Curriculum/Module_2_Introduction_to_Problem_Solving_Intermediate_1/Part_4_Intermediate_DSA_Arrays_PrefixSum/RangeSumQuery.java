package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_4_Intermediate_DSA_Arrays_PrefixSum;

import java.util.ArrayList;
import java.util.Arrays;

/*
 Problem Description
You are given an integer array A of length N.
You are also given a 2D integer array B with dimensions M x 2, where each row denotes a [L, R] query.
For each query, you have to find the sum of all elements from L to R indices in A (0 - indexed).
More formally, find A[L] + A[L + 1] + A[L + 2] +... + A[R - 1] + A[R] for each query.

Problem Constraints
1 <= N, M <= 105
1 <= A[i] <= 109
0 <= L <= R < N

Input Format
The first argument is the integer array A.
The second argument is the 2D integer array B.

Output Format
Return an integer array of length M where ith element is the answer for ith query in B.

Example Input
Input 1:
A = [1, 2, 3, 4, 5]
B = [[0, 3], [1, 2]]
Input 2:

A = [2, 2, 2]
B = [[0, 0], [1, 2]]
 */
public class RangeSumQuery {

    public static void main(String[] args) {

        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<ArrayList<Integer>> B = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 3)),
                new ArrayList<>(Arrays.asList(1, 2))));*/
     //   ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 2, 2));
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, -1, 0));
        ArrayList<ArrayList<Integer>> B = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 2)),
                new ArrayList<>(Arrays.asList(1, 2))));*/
        RangeSumQuery rangeSumQuery = new RangeSumQuery();
        /*ArrayList<Long> preFix =  rangeSumQuery.calculatePrefixSum(arr);
        System.out.println("Sum in Range="+rangeSumQuery.rangeSum(preFix, B));*/
        //System.out.println("In one Method Sum in Range="+rangeSumQuery.rangeSumInMethod(arr, B));
        //ArrayList<Long> A = new ArrayList<>(Arrays.asList(1l, 2l, 3l, 4l, 5l));
        //System.out.println("Prefix in same array="+rangeSumQuery.calculatePrefixSumInSameArray(A));
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, -1, 0));
        ArrayList<ArrayList<Integer>> B = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 2)),
                new ArrayList<>(Arrays.asList(1, 2))));*/
        //output 1, 3, 3, 3, 1, 3, 2, 2, 2, 6
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-3, -3, 3,5,4,1,7,4,7,-7));
        ArrayList<ArrayList<Integer>> B = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 2)),
                new ArrayList<>(Arrays.asList(1, 4)),
                new ArrayList<>(Arrays.asList(4, 6)),
                new ArrayList<>(Arrays.asList(4, 6)),
                new ArrayList<>(Arrays.asList(3, 3)),
                new ArrayList<>(Arrays.asList(4, 6)),
                new ArrayList<>(Arrays.asList(3, 4)),
                new ArrayList<>(Arrays.asList(7, 9)),
                new ArrayList<>(Arrays.asList(5, 6)),
                new ArrayList<>(Arrays.asList(3, 8))
        ));
       // System.out.println("In profit Range="+rangeSumQuery.rangeSumInMethod_2(arr, B));
        System.out.println("In profit Range="+rangeSumQuery.rangeSumInMethod_2_optimize(arr, B));
    }

    public ArrayList<Long> calculatePrefixSum(ArrayList<Integer> A){
        ArrayList<Long> prefix = new ArrayList<>();
        prefix.add(Long.valueOf(A.get(0)));
        for(int i=1;i<=A.size()-1;i++){
            prefix.add(prefix.get(i-1) + A.get(i));
        }
        return prefix;
    }
    public ArrayList<Long> calculatePrefixSumInSameArray(ArrayList<Long> A){
       // A.add(Long.valueOf(A.get(0)));
        for(int i=1;i<=A.size()-1;i++){
            A.set(i,A.get(i-1) + A.get(i));
        }
        return A;
    }
    public ArrayList<Long> rangeSum(ArrayList<Long> preFix, ArrayList<ArrayList<Integer>> B) {
        ArrayList<Long> randPreFix = new ArrayList<>();
        for(int i=0;i<B.size();i++){
            int l = B.get(i).get(0);
            int r = B.get(i).get(1);
            if(l == 0) {
                randPreFix.add(Long.valueOf(preFix.get(r)));
            }
            else {
                randPreFix.add(Long.valueOf(preFix.get(r)) - Long.valueOf(preFix.get(l - 1)));
            }
        }
        return randPreFix;
    }



    public ArrayList<Long> rangeSumInMethod(ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> B) {
        ArrayList<Long> preFix =  calculatePrefixSum(arr);
        ArrayList<Long> randPreFix = new ArrayList<>();
        for(int i=0;i<B.size();i++){
            int l = B.get(i).get(0);
            int r = B.get(i).get(1);
            if(l == 0)
                randPreFix.add(preFix.get(r));
            else
                randPreFix.add(preFix.get(r) - preFix.get(l-1));
        }
        return randPreFix;
    }
    public ArrayList<Integer> rangeSumInMethod_2_optimize(ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> B) {
        int c =0;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)>=0)
                arr.set(i, ++c);
            else
                 arr.set(i, 0);
        }
        ArrayList<Integer> randPreFix = new ArrayList<>();
        for (int i = 0; i < B.size(); i++) {
            int l = B.get(i).get(0);
            int r = B.get(i).get(1);
            if (l == 0) {
                randPreFix.add(arr.get(r));
            }
            else {
                if(arr.get(r) ==0)
                    randPreFix.add(arr.get(r-1) - arr.get(l - 1));
                else
                    randPreFix.add(arr.get(r) - arr.get(l - 1));
            }
        }
        return randPreFix;
    }

    public ArrayList<Integer> rangeSumInMethod_3_optimize(ArrayList<Integer> A, ArrayList<ArrayList<Integer>> B) {
        A.set(0,(A.get(0)>=0?1:0));
        for(int i=1;i<A.size();i++){
            if(A.get(i)>=0)
                A.set(i,(A.get(i-1)+1));
            else
                A.set(i, A.get(i-1));
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<B.size();i++){
            int l = B.get(i).get(0);
            int r = B.get(i).get(1);
            ans.add(A.get(r)-(l>0?A.get(l-1):0));
        }
        return ans;
    }
    public ArrayList<Integer> rangeSumInMethod_2(ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> B) {
        ArrayList<Long> preFix =  calculatePrefixSum(arr);
        ArrayList<Integer> randPreFix = new ArrayList<>();
        for(int i=0;i<B.size();i++){
            int count =0;
            for(int j=B.get(i).get(0);j<=B.get(i).get(1);j++){
                if(arr.get(j)>=0){
                   count ++;
                }
            }
            randPreFix.add(count);
            /*int l = B.get(i).get(0);
            int r = B.get(i).get(1);
            if(l == 0)
                randPreFix.add(preFix.get(r));
            else
                randPreFix.add(preFix.get(r) - preFix.get(l-1));*/
        }
        return randPreFix;
    }

    public ArrayList<Long> rangeSumInMethod_1(ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> B) {
        ArrayList<Long> prefixsum = new ArrayList<>();
        prefixsum.add((long)arr.get(0));
        for(int i = 1; i < arr.size(); i++){
            prefixsum.add(prefixsum.get(i-1)+(long)arr.get(i));
        }
        ArrayList<Long> sum = new ArrayList<>();
        for(int i = 0; i < B.size(); i++){
            if(B.get(i).get(0)==0){
                sum.add((prefixsum.get(B.get(i).get(1))));
            }else{
                sum.add((prefixsum.get(B.get(i).get(1)))-(prefixsum.get(B.get(i).get(0)-1)));
            }
        }
        return sum;
    }
}
