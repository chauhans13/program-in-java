package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1;

import java.util.ArrayList;
import java.util.List;

/*
  Zero Coins:
  There are N bags numbers 1 to N, Each bag consisting the coins denoted by an integer Array A of size N
  You have to perform M Operations given by an integer array B to N.
  for each operation (1 <=i<=M)

  1. You are given an integer B[i]. Decrement 1 coin from all the bags numbered same as all the divisors
   of B[i]. After each operation, count the total number of bags having 0 coins.
   Note: if the number of coin is already 0 in the bag then you will not decrement the coin from the bag.

  Problem Constrains:
  1<=N, M<=1000
  1<=A[i]<=1000
  1<=B[i]<=N
  Input:
  A=[3, 1,4,2]
  B=[2,4,3]
  output:
  [1,1,2]


 */
public class ZeroCoins {

    public static void main(String[] args) {

        int[] a ={3,1,4,2};
        int[] b = {2,4,3};

        System.out.println(findZeroCoins(a,b));
    }

    private static List<Integer> findZeroCoins(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<b.length;i++){
            for(int j=1;j<Math.sqrt(b[i]);j++){
                if(b[i]%j==0){
                    if(j<=a.length && a[j-1]>0)
                        a[j-1]--;
                    if((b[i]/j)!=j && a[(b[i]/j)-1]>0)
                        a[(b[i]/j)-1]--;
                }
            }
            int count =0;
            for(int k=0;k<a.length;k++){
                if(a[k] == 0)
                    count++;
            }
            res.add(count);
        }
        return res;
    }
}
