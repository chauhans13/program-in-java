package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_15_Advance_DSA_4_Context;
/*
you hava an infinite grid in which you have four types of moves
L, R, U, D
now you are given a string A consisting of characters L, R, U and D
A grid have many breakpoints. you start from the initial point and move to the first break point in the shortest path then from the first you move to the second breakpoint in the shortest path this goes to till the breakpoint but you don't koinw the order of breakpoint s you have  visited now you have tot find the minimum number of breakpoint
 gird is infinite you can start any point

 */
public class FindMinimumBreakpoints {
    public static void main(String[] args) {


    String A = "DDDRLRLL";  // Example input
    int minBreakpoints = findMinimumBreakpoints(A);
    System.out.println(minBreakpoints);  // Expected output: 4
    }

    public static int findMinimumBreakpoints(String A) {
        int breakpoints = 1;  // Start with 1 since the initial point is a breakpoint
        char prevMoveType = getMoveType(A.charAt(0));  // Horizontal ('H') or Vertical ('V')

        for (int i = 1; i < A.length(); i++) {
            char currentMoveType = getMoveType(A.charAt(i));
            if (currentMoveType != prevMoveType) {  // Direction change → breakpoint
                breakpoints++;
                prevMoveType = currentMoveType;
            }
        }

        return breakpoints;
    }

    // Utility method to classify moves as vertical (U/D) or horizontal (L/R)
    private static char getMoveType(char move) {
        return (move == 'L' || move == 'R') ? 'H' : 'V';
    }
}
