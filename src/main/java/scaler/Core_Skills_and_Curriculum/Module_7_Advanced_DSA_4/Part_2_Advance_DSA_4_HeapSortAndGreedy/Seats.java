package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_2_Advance_DSA_4_HeapSortAndGreedy;

import java.util.ArrayList;

/*
Q1. Seats
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

There is a row of seats represented by string A. Assume that it contains N seats adjacent to each other.
There is a group of people who are already seated in that row randomly. i.e. some are sitting together & some are scattered.





An occupied seat is marked with a character 'x' and an unoccupied seat is marked with a dot ('.')

Now your target is to make the whole group sit together i.e. next to each other, without having any vacant seat between them in such a way that the total number of hops or jumps to move them should be minimum.

In one jump a person can move to the adjacent seat (if available).

NOTE: 1. Return your answer modulo 107 + 3.







Problem Constraints

1 <= N <= 1000000
A[i] = 'x' or '.'



Input Format

The first and only argument is a string A of size N.



Output Format

Return an integer denoting the minimum number of jumps required.



Example Input

Input 1:

 A = "....x..xx...x.."
Input 2:

 A = "....xxx"


Example Output

Output 1:

 5
Output 2:

 0


Example Explanation

Explanation 1:

 Here is the row having 15 seats represented by the String (0, 1, 2, 3, ......... , 14)
                 . . . . x . . x x . . . x . .
 Now to make them sit together one of approaches is -
                 . . . . . . x x x x . . . . .
 Steps To achieve this:
 1) Move the person sitting at 4th index to 6th index: Number of jumps by him =   (6 - 4) = 2
 2) Bring the person sitting at 12th index to 9th index: Number of jumps by him = (12 - 9) = 3
 So, total number of jumps made: 2 + 3 = 5 which is the minimum possible.

 If we other ways to make them sit together but the number of jumps will exceed 5 and that will not be minimum.

Explanation 2:

 They are already together. So, the cost is zero.
 */
public class Seats {
    public static void main(String[] args) {
        Seats seats = new Seats();
        String A = "....x..xx...x..";
        System.out.println("Return an integer denoting the minimum number of jumps required.\n");
        System.out.println(seats.seats(A));
    }

    private int seats(String A) {
        int moves = 0;
        int MOD = 10000003;
        ArrayList<Integer> occSeat = new ArrayList<>();
        for(int i=0;i<A.length();i++){
            if(A.charAt(i) == 'x')
                occSeat.add(i);
        }
        if(occSeat.size() == 0) return 0;
        int medianIndex = occSeat.size()/2;
        int medianValue = occSeat.get(medianIndex);
        for(int i=0;i<occSeat.size();i++){
            int targetPosition = medianValue - medianIndex + i;
            moves = (moves + Math.abs(occSeat.get(i) - targetPosition)) % MOD;
        }
        return moves;
    }

    public int Boutseats(String A) {
        ArrayList<Integer> X = new ArrayList<>();

        int mod = 10000003;

        for(int i=0 ; i<A.length() ; i++){
            if(A.charAt(i)=='x'){
                X.add(i);
            }
        }
//finding the median value

        int N = X.size();
        int Mid = 0;

        if(N%2==0) { Mid = N/2-1; }else { Mid = N/2; }

        int x = Mid;
        int jump = 0;
        int position=1;

        while(x>0){
            jump = jump%mod + ((X.get(Mid)-position) - (X.get(Mid-position)))%mod;
            position++;
            x--;
        }
        int y = Mid+1;
        int pos = 1;

        while(y<N){
            jump = jump%mod + ( X.get(Mid+pos) - ( X.get(Mid)+pos) )%mod;
            pos++;
            y++;
        }

        return jump%mod;
    }
}
