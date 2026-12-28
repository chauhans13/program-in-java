package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_12_Advance_DSA_4_Graphs3MSTPrimsAlgoAndDijkstraAlgo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/*
Q1. Possibility of Finishing
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

There are a total of A courses you have to take, labeled from 1 to A.

Some courses may have prerequisites, for example to take course 2 you have to first take course 1, which is expressed as a pair: [1,2].

So you are given two integer array B and C of same size where for each i (B[i], C[i]) denotes a pair.

Given the total number of courses and a list of prerequisite pairs, is it possible for you to finish all courses?

Return 1 if it is possible to finish all the courses, or 0 if it is not possible to finish all the courses.



Problem Constraints

1 <= A <= 6*104

1 <= length(B) = length(C) <= 105

1 <= B[i], C[i] <= A



Input Format

The first argument of input contains an integer A, representing the number of courses.

The second argument of input contains an integer array, B.

The third argument of input contains an integer array, C.



Output Format

Return 1 if it is possible to finish all the courses, or 0 if it is not possible to finish all the courses.



Example Input

Input 1:

 A = 3
 B = [1, 2]
 C = [2, 3]
Input 2:

 A = 2
 B = [1, 2]
 C = [2, 1]


Example Output

Output 1:

 1
Output 2:

 0


Example Explanation

Explanation 1:

 It is possible to complete the courses in the following order:
    1 -> 2 -> 3
Explanation 2:

 It is not possible to complete all the courses.
 */
public class PossibilityOfFinishing {
    public static void main(String[] args) {
        PossibilityOfFinishing finishing = new PossibilityOfFinishing();
       /* int A = 3;
        ArrayList<Integer> B = new ArrayList<>(Arrays.asList(1,2));
        ArrayList<Integer> C = new ArrayList<>(Arrays.asList(2,3));*/
        int A = 3;
        ArrayList<Integer> B = new ArrayList<>(Arrays.asList(1,2,3));
        ArrayList<Integer> C = new ArrayList<>(Arrays.asList(2,3,1));
        System.out.println(finishing.canFinishCourses(A,B,C));
    }
    private int canFinishCourses(int A, ArrayList<Integer> B, ArrayList<Integer> C) {
        int indegree[] = new int[A+1];
        ArrayList<Integer> direction = new ArrayList<>();
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>(A+1);
        for(int i=0;i<=A;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<B.size();i++){
            graph.get(B.get(i)).add(C.get(i));
            indegree[C.get(i)]++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i=1;i<=A;i++){
            if(indegree[i] == 0) {
                pq.add(i);

            }
        }
        while (!pq.isEmpty()){
            int currentNode = pq.poll();
            direction.add(currentNode);
            for(int nbr:graph.get(currentNode)){
                indegree[nbr]--;
                if(indegree[nbr]==0){
                    pq.add(nbr);

                }
            }
        }
        return (direction.size() == A) ? 1 :-1;
    }
}
