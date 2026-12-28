package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_2_Advance_DSA_4_HeapSortAndGreedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/*
Q2. Finish Maximum Jobs
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

There are N jobs to be done, but you can do only one job at a time.





Given an array A denoting the start time of the jobs and an array B denoting the finish time of the jobs.

Your aim is to select jobs in such a way so that you can finish the maximum number of jobs.

Return the maximum number of jobs you can finish.







Problem Constraints

1 <= N <= 105

1 <= A[i] < B[i] <= 109



Input Format

The first argument is an integer array A of size N, denoting the start time of the jobs.
The second argument is an integer array B of size N, denoting the finish time of the jobs.



Output Format

Return an integer denoting the maximum number of jobs you can finish.



Example Input

Input 1:

 A = [1, 5, 7, 1]
 B = [7, 8, 8, 8]
Input 2:

 A = [3, 2, 6]
 B = [9, 8, 9]


Example Output

Output 1:

 2
Output 2:

 1


Example Explanation

Explanation 1:

 We can finish the job in the period of time: (1, 7) and (7, 8).
Explanation 2:

 Since all three jobs collide with each other. We can do only 1 job.
 */
public class FinishMaximumJobs {
    public static void main(String[] args) {
        FinishMaximumJobs jobs = new FinishMaximumJobs();
        /*ArrayList<Integer> startTime = new ArrayList<>(Arrays.asList(1, 5, 7, 1));
        ArrayList<Integer> endTime = new ArrayList<>(Arrays.asList(7, 8, 8, 8));*/
        ArrayList<Integer> startTime = new ArrayList<>(Arrays.asList(4,4,8,15,6));
        ArrayList<Integer> endTime = new ArrayList<>(Arrays.asList(9,5,15,16,7));
        System.out.println("Return an integer denoting the maximum number of jobs you can finish");
        System.out.println(jobs.findMaxJobs(startTime,endTime));
    }

    private int findMaxJobs(ArrayList<Integer> startTime, ArrayList<Integer> endTime) {
        ArrayList<Jobs> jobs = new ArrayList<>();
        for(int i=0;i<startTime.size();i++){
            jobs.add(new Jobs(startTime.get(i),endTime.get(i)));
        }
        Collections.sort(jobs, new EndtimeCompartor());
        int maxJobs=1;
        int prevEndTime = jobs.get(0).endTime;
        for(int i=1;i<jobs.size();i++){
            if(jobs.get(i).startTime>=prevEndTime){
                maxJobs++;
                prevEndTime = jobs.get(i).endTime;
            }
        }
        return maxJobs;
    }
}

class Jobs {
    int startTime;
    int endTime;
    Jobs(int startTime,int endTime){
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
class EndtimeCompartor implements Comparator<Jobs>{
    public int compare(Jobs j1, Jobs j2){
        if(j1.endTime == j2.endTime){
            return 1;
        }else{
            return j1.endTime - j2.endTime;
        }
    }
}