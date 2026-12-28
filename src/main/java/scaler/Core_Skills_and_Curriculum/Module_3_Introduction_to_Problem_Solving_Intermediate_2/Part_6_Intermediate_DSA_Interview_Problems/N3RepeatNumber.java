package scaler.Core_Skills_and_Curriculum.Module_3_Introduction_to_Problem_Solving_Intermediate_2.Part_6_Intermediate_DSA_Interview_Problems;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
You're given a read-only array of N integers. Find out if any integer occurs more than N/3 times in the array in linear time and constant additional space.
If so, return the integer. If not, return -1.

If there are multiple solutions, return any one.

Note: Read-only array means that the input array should not be modified in the process of solving the problem



Problem Constraints
1 <= N <= 7*105
1 <= A[i] <= 109


Input Format
The only argument is an integer array A.


Output Format
Return an integer.


Example Input
Input 1:
[1 2 3 1 1]
Input 2:
[1 2 3]


Example Output
Output 1:
1
Output 2:
-1


Example Explanation
Explanation 1:
1 occurs 3 times which is more than 5/3 times.
Explanation 2:
No element occurs more than 3 / 3 = 1 times in the array.
 */
public class N3RepeatNumber {
    public static void main(String[] args) {

        N3RepeatNumber repeatNumber = new N3RepeatNumber();
        // output 1
       // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 1, 1));
        // output -1
        //ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3));
        //output 1
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 1, 1, 2, 3, 5, 7));

        //output 1000110
        /*ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1000697, 1000110, 1000110, 1000671, 1000941, 1000304, 1000110, 1000742,
                1000160, 1000558, 1000110, 1000110, 1000110, 1000650, 1000200, 1000110, 1000133, 1000110, 1000548, 1000002, 1000397,
                1000110, 1000533, 1000724, 1000110, 1000882, 1000110, 1000515, 1000110, 1000110, 1000110, 1000181, 1000051, 1000110,
                1000110, 1000644, 1000110, 1000301, 1000110, 1000040, 1000424, 1000336, 1000426, 1000244, 1000485, 1000439, 1000554,
                1000110, 1000110, 1000497, 1000836, 1000760, 1000110, 1000135, 1000872, 1000110, 1000739, 1000242, 1000790, 1000110,
                1000384, 1000110, 1000384, 1000110, 1000713, 1000110, 1000110, 1000048, 1000110, 1000172, 1000727, 1000502, 1000649,
                1000830, 1000387, 1000953, 1000110, 1000640, 1000291, 1000612, 1000389, 1000110, 1000698, 1000462, 1000054, 1000110,
                1000110, 1000181, 1000221, 1000408, 1000110, 1000905, 1000110, 1000532, 1000939, 1000110, 1000817, 1000388, 1000069,
                1000110, 1000163, 1000453, 1000847, 1000908, 1000395, 1000574, 1000127, 1000132, 1000110, 1000110, 1000201, 1000689));*/
        //System.out.println(""+repeatNumber.repeatedNumber(arr));
        System.out.println(""+repeatNumber.repeatedNumber_1(arr));
    }

    private int repeatedNumber(ArrayList<Integer> arr) {
        int count1 =0;
        int count2 = 0;
        int condidate1 = arr.get(0);
        int condidate2 = arr.size()>2?arr.get(1):arr.get(0);
        for(int i=0;i<arr.size();i++){
            if(count1 == 0){
                condidate1 = arr.get(i);
                count1 = 1;
            }else  if(count2 == 0) {
                condidate2 = arr.get(i);
                count2 = 1;
            }
            else if(condidate1 == arr.get(i)){
                count1++;
            }else{
                count1--;
                count2--;
            }

        }
        // verifed the condidate majaority
        count1 =0;
        count2 =0;
        for(int i=0;i<arr.size();i++){
            if(condidate1 == arr.get(i)){
                count1 ++;
            }else if(condidate2 == arr.get(i)){
                count2 ++;
            }
        }

        if(count1 > arr.size()/3){
            return condidate1;
        }
        else if(count2 > arr.size()/3){
            return condidate2;
        }
        else{
            return -1;
        }
    }

    public int repeatedNumber_1(ArrayList<Integer> arr) {
        if (arr == null || arr.size() == 0) {
            return -1;
        }

        Integer candidate1 = null, candidate2 = null;
        int count1 = 0, count2 = 0;

        for (Integer num : arr) {
            if (num.equals(candidate1)) {
                count1++;
            } else if (num.equals(candidate2)) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;

        for (Integer num : arr) {
            if (num.equals(candidate1)) {
                count1++;
            } else if (num.equals(candidate2)) {
                count2++;
            }
        }

        if (count1 > arr.size() / 3) {
            return candidate1;
        } else if (count2 > arr.size() / 3) {
            return candidate2;
        }

        return -1;
    }
}
