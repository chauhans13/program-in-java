package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_3_Advance_DSA_Arrays_Interview_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/*
Problem Description
Given a collection of intervals, merge all overlapping intervals.



Problem Constraints
1 <= Total number of intervals <= 100000.



Input Format
First argument is a list of intervals.



Output Format
Return the sorted list of intervals after merging all the overlapping intervals.



Example Input
Input 1:

[1,3],[2,6],[8,10],[15,18]


Example Output
Output 1:

[1,6],[8,10],[15,18]


Example Explanation
Explanation 1:

Merge intervals [1,3] and [2,6] -> [1,6].
so, the required answer after merging is [1,6],[8,10],[15,18].
No more overlapping intervals present.
 */


/**
 * Definition for an interval.
 * public class Interval {
 *     int start;
 *     int end;
 *     Interval() { start = 0; end = 0; }
 *     Interval(int s, int e) { start = s; end = e; }
 * }
 */
public class MergeOverlappingIntervals {
    public static void main(String[] args) {
        MergeOverlappingIntervals overlappingIntervals = new MergeOverlappingIntervals();
        ArrayList<Interval> interval= new ArrayList<>(Arrays.asList());

        System.out.println(""+overlappingIntervals.merge(interval));
    }

    public ArrayList<Interval> merge(ArrayList<Interval> intervals) {
        Collections.sort(intervals, (a,b) -> {
            return (a.start-b.start);
        });
        int curr_start = intervals.get(0).start;
        int curr_end = intervals.get(0).end;
        ArrayList<Interval> ans = new ArrayList<Interval>();
        for(int i=1;i<intervals.size();i++){
            if(curr_end >=intervals.get(i).start){
                curr_end=Math.max(curr_end,intervals.get(i).end);
            }else{
                ans.add(new Interval(curr_start,curr_end));
                curr_start=intervals.get(i).start;
                curr_end = intervals.get(i).end;
            }
        }
        ans.add(new Interval(curr_start,curr_end));
        return ans;
    }
}
