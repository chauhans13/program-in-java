package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_5_Advance_DSA_Bit_Manipulation_2;

import java.util.Arrays;

public class BenjaminAnd {
    public static void main(String[] args) {
        BenjaminAnd pair = new BenjaminAnd();
        int[] arr = {1,2,3};
        int[] arr1 = {0,1,2};
        System.out.println("Return a single integer that is the maximum A[i] & A[j]="+ Arrays.toString(pair.findPairBit(arr,arr1)));
    }

    private int[] findPairBit(int[] A,int[] B) {
        int ans[] = new int[B.length];
        for(int i=0;i<B.length;i++){
            int count =0;
            for(int j=0;j<A.length;j++){
                if(checkBit(A[j],B[i])){
                    count ++;
                }
            }
            ans[i] = (count * (count -1))/2;
        }
        return ans;
    }

    private boolean checkBit(int n, int bit) {
        if((n & (1<<bit))==0)
            return false;
        return true;
    }
}
