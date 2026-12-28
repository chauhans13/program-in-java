package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_15_Advance_DSA_4_Context;

import java.util.*;
/*
there are n jobs to done,but you can do one job at a time,
given an array A denoting the start time of the jobs and b denoting
 the finish time of the jobs you r aim is select the jobs in such a
 way so that you can finish the maximumno of jobs in java
 */
public class MaximumJobs {
    public static void main(String[] args) {
        int[] start = {1, 3, 2, 5, 8, 5};
        int[] finish = {2, 4, 6, 7, 9, 9};

        int maxJobs = getMaxJobs(start, finish);
        System.out.println("Maximum number of jobs: " + maxJobs);  // Expected: 4
    }

    public static int getMaxJobs(int[] start, int[] finish) {
        int n = start.length;
        Job[] jobs = new Job[n];

        // Create Job objects for start and finish times
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(start[i], finish[i]);
        }

        // Sort jobs by their finish time
        Arrays.sort(jobs, Comparator.comparingInt(job -> job.finish));

        int count = 1;  // First job is always selected
        int lastFinishTime = jobs[0].finish;

        // Select jobs that start after the last selected job's finish time
        for (int i = 1; i < n; i++) {
            if (jobs[i].start >= lastFinishTime) {
                count++;
                lastFinishTime = jobs[i].finish;
            }
        }

        return count;
    }

    static class Job {
        int start, finish;

        Job(int start, int finish) {
            this.start = start;
            this.finish = finish;
        }
    }
}
