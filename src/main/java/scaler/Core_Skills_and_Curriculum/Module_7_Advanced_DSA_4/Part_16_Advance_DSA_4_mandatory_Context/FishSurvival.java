package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_16_Advance_DSA_4_mandatory_Context;

import java.util.Stack;
/*
There are n fishes in the see. the size of the ith fish is given by A[I].
initial the ith fist is at position I, each of them move either towards the left or right. the direction of the fish is given by the string B where B[i] = 'L' denotes that the ith fish is moving towards left and  B[i] = 'R' denotes that the fish is moving to the right. All the fishes move the  same speed.
if tow fishes meet each other they fight with each other and the fish with the smaller size get killed. if both the fishes have same size then noth get killed in the fight.
find the count of fishes that will be alive at the end.

A = [2,4,4]
B = "RRL"
output: 1
A = [3,2,1,2]
B = "LRLL"
output =1
 */
public class FishSurvival {
    public static int countAliveFishes(int[] A, String B) {
        int n = A.length;
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < n; i++) {
            if (B.charAt(i) == 'R') {
                stack.push(i); // Push the index of the fish moving to the right
            } else {
                // Fish moving to the left
                while (!stack.isEmpty() && B.charAt(stack.peek()) == 'R' && A[stack.peek()] < A[i]) {
                    stack.pop(); // The fish moving to the right is killed
                }
                if (stack.isEmpty() || B.charAt(stack.peek()) == 'L') {
                    stack.push(i); // The fish moving to the left survives
                }
            }
        }
        
        return stack.size();
    }

    public static void main(String[] args) {
        int[] A1 = {2, 4, 4};
        String B1 = "RRL";
        System.out.println(countAliveFishes(A1, B1)); // Output: 1

        int[] A2 = {3, 2, 1, 2};
        String B2 = "LRLL";
        System.out.println(countAliveFishes(A2, B2)); // Output: 1
    }
}