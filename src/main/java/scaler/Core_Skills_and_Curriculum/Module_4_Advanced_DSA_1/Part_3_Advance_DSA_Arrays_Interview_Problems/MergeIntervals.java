package scaler.Core_Skills_and_Curriculum.Module_4_Advanced_DSA_1.Part_3_Advance_DSA_Arrays_Interview_Problems;

import java.util.ArrayList;
import java.util.Arrays;

/*
Problem Description
You have a set of non-overlapping intervals. You are given a new interval [start, end], insert this new interval into the set of intervals (merge if necessary).

You may assume that the intervals were initially sorted according to their start times.



Problem Constraints
0 <= |intervals| <= 105



Input Format
First argument is the vector of intervals

second argument is the new interval to be merged



Output Format
Return the vector of intervals after merging



Example Input
Input 1:

Given intervals [1, 3], [6, 9] insert and merge [2, 5] .
Input 2:

Given intervals [1, 3], [6, 9] insert and merge [2, 6] .


Example Output
Output 1:

 [ [1, 5], [6, 9] ]
Output 2:

 [ [1, 9] ]


Example Explanation
Explanation 1:

(2,5) does not completely merge the given intervals
Explanation 2:

(2,6) completely merges the given intervals
 */
public class MergeIntervals {
    public static void main(String[] args) {
        MergeIntervals mergeIntervals = new MergeIntervals();

        ArrayList<Interval> intervalAList= new ArrayList<>();
        intervalAList.add(new Interval(1,3));
        intervalAList.add(new Interval(6,9));
        Interval newInterval = new Interval(2,5);
        System.out.println(""+mergeIntervals.insert(intervalAList,newInterval));
    }

    private ArrayList<Interval> insert(ArrayList<Interval> intervals, Interval newInterval) {
        ArrayList<Interval> ans = new ArrayList<Interval>();
        int ns = newInterval.start;
        int ne = newInterval.end;
        int n = intervals.size();
        for (int i = 0; i < n; i++) {
            Interval currentInterval = intervals.get(i);
            if (ns > currentInterval.end) {
                ans.add(currentInterval);
            } else if (currentInterval.start > ne) {
                ans.add(new Interval(ns, ne));
                for (int j = i; j < n; j++) {
                    ans.add(intervals.get(j));
                }
                return ans;
            } else {
                ns = Math.min(ns, currentInterval.start);
                ne = Math.max(ne, currentInterval.end);
            }
        }
        ans.add(new Interval(ns, ne));
        return ans;

    }
}
