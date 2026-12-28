package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_6_Intermediate_DSA_Interview_Problems;

/*
Given a binary string A. It is allowed to do at most one swap between any 0 and 1. Find and return the length of the longest consecutive 1’s that can be achieved.


Input Format

The only argument given is string A.
Output Format

Return the length of the longest consecutive 1’s that can be achieved.
Constraints

1 <= length of string <= 1000000
A contains only characters 0 and 1.
For Example

Input 1:
    A = "111000"
Output 1:
    3

Input 2:
    A = "111011101"
Output 2:
    7
 */
public class LengthOfLongestConsecutiveOnes {
    public static void main(String[] args) {
        LengthOfLongestConsecutiveOnes ones = new LengthOfLongestConsecutiveOnes();
        //output 3
       //String str ="111000";///
        //output 7
        //String str ="111011101";
        //output 8
        //String str ="00000011111111";////
        //output 7
        //String str ="1000010001111110";
        //output 9
        String str ="1111111100101000101001110000101000";

        System.out.println("Find and return the length of the longest consecutive 1’s that can be Swapped="+ones.findLengthOfLongestConsecutiveOnesWithSwap(str));
        //System.out.println("Find and return the length of the longest consecutive 1’s that can be achieved="+ones.findLengthOfLongestConsecutiveOnes(str));

    }


    private int findLengthOfLongestConsecutiveOnesWithSwap(String str) {
        int maxConsecutive = 0;
        char[] chars = str.toCharArray();
        int tcount =0 ;
        for(int  i =0 ; i<chars.length ;i++){
            if(chars[i]=='1'){
                tcount++;
            }
        }
        if(tcount==chars.length){
            return chars.length;
        }
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0') {
               int l = i - 1, r = i + 1, countL = 0, countR = 0;
                while (l >= 0 && chars[l] == '1') {
                    countL++;
                    l--;
                }
                while (r < chars.length && chars[r] == '1') {
                    countR++;
                    r++;
                } if(countL+countR==tcount){
                    maxConsecutive= Math.max(maxConsecutive,countL+countR);
                }
                else
                    maxConsecutive = Math.max(maxConsecutive, countL + countR + 1);
            }
        }

        return maxConsecutive;
    }
    private int findLengthOfLongestConsecutiveOnes(String str) {
        int maxConsective = 0;
        char[] chars= str.toCharArray();
        boolean isFoundZero = false;
        for(int i=0;i<chars.length;i++){
            if(chars[i] == 0){
                isFoundZero = true;
                int l =0,r=0, countL=0, countR=0;
                while(l>=0 && chars[l]==1){
                    countL ++;
                    l--;
                }
                while(r<chars.length && chars[r]==1){
                    countR ++;
                    r++;
                }
                maxConsective = Math.max(maxConsective,countL+countR+1);
            }else if(chars[i] ==1 && !isFoundZero){
                maxConsective = 1;
            }

        }

        return maxConsective;
    }



}
