package scaler.Core_Skills_and_Curriculum.Module_2_Introduction_to_Problem_Solving_Intermediate_1.Part_5_Intermediate_DSA_Arrays_CarryForward_And_Subarrays;

public class SpecialSubsequences {

    public static void main(String[] args) {
        SpecialSubsequences subsequences = new SpecialSubsequences();
        String str = "ABCGAG";
        String findStr = "AG";

        System.out.println("count SpecialSubsequences ="+subsequences.countOfSubSequences(str,findStr));
    }
    public long countOfSubSequences(String str, String findStr){
        long count = 0;
        long prefixSum = 0;

        for(int i =0;i<str.length();i++){
         if(findStr.charAt(0) == str.charAt(i)) prefixSum ++;
         if(findStr.charAt(1)== str.charAt(i)) count +=prefixSum;
        }
        return count;
    }
}
