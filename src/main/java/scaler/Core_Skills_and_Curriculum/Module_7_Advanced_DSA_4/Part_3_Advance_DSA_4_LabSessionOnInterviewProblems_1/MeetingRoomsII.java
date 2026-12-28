package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_3_Advance_DSA_4_LabSessionOnInterviewProblems_1;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q3. Meeting Rooms II
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

You are given an array B of meeting time intervals where each interval is represented as [start, end] (with start < end). You need to find the minimum number of conference rooms required to host all the meetings.


Problem Constraints

1 <= B.length <= 104
0 <= start < end <= 106


Input Format

The first line contains an integer n, the number of meetings.
The next n lines each contain two space-separated integers start and end representing the start and end times of the meetings.


Output Format

Output a single integer representing the minimum number of conference rooms required.


Example Input

Input 1:
A = 3
B = [ [0, 30],
      [5, 10],
      [15, 20] ]
Input 2:
A = 1
B = [ [0, 1] ]


Example Output

Output 1:
2
Output 2:
1


Example Explanation

Explanation 1:
We need two rooms:

Room 1: [0, 30]

Room 2: [5, 10], [15, 20]
Explanation 2:
Since there is only one meeting, we need one room
 */
public class MeetingRoomsII {
    public static void main(String[] args) {

        MeetingRoomsII meetingRoomsII = new MeetingRoomsII();
        int A = 3;
        ArrayList<ArrayList<Integer>> timeInterval = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0,30)),
                new ArrayList<>(Arrays.asList(5,10)),
                new ArrayList<>(Arrays.asList(15,20))
        ));
        ArrayList[] grap = new ArrayList[10];

        System.out.println("Output a single integer representing the minimum number of conference rooms required.\n");
        System.out.println(meetingRoomsII.findMinimumNumberOfConferenceRoom(A,timeInterval));

    }


    private int findMinimumNumberOfConferenceRoom(int A, ArrayList<ArrayList<Integer>> timeInterval) {
        if (A == 0) return 0;
        int[] startTimes = new int[A];
        int[] endTimes = new int[A];
        for (int i = 0; i < A; i++) {
            startTimes[i] = timeInterval.get(i).get(0);
            endTimes[i] = timeInterval.get(i).get(1);
        }
        Arrays.sort(startTimes);
        Arrays.sort(endTimes);
        int roomsRequired = 0;
        int maxRooms = 0;
        int i = 0, j = 0;
        while (i < A) {
            if (startTimes[i] < endTimes[j]) {
                roomsRequired++;
                i++;
            } else {
                roomsRequired--;
                j++;
            }
            maxRooms = Math.max(maxRooms, roomsRequired);
        }

        return maxRooms;
    }

}

