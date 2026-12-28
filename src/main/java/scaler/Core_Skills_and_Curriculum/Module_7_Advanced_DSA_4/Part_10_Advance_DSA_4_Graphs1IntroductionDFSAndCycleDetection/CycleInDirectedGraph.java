package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_10_Advance_DSA_4_Graphs1IntroductionDFSAndCycleDetection;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q1. Cycle in Directed Graph
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an directed graph having A nodes. A matrix B of size M x 2 is given which represents the M edges such that there is a edge directed from node B[i][0] to node B[i][1].

Find whether the graph contains a cycle or not, return 1 if cycle is present else return 0.

NOTE:

The cycle must contain atleast two nodes.
There are no self-loops in the graph.
There are no multiple edges between two nodes.
The graph may or may not be connected.
Nodes are numbered from 1 to A.
Your solution will run on multiple test cases. If you are using global variables make sure to clear them.


Problem Constraints

2 <= A <= 105

1 <= M <= min(200000,A*(A-1))

1 <= B[i][0], B[i][1] <= A



Input Format

The first argument given is an integer A representing the number of nodes in the graph.

The second argument given a matrix B of size M x 2 which represents the M edges such that there is a edge directed from node B[i][0] to node B[i][1].



Output Format

Return 1 if cycle is present else return 0.



Example Input

Input 1:

 A = 5
 B = [  [1, 2]
        [4, 1]
        [2, 4]
        [3, 4]
        [5, 2]
        [1, 3] ]
Input 2:

 A = 5
 B = [  [1, 2]
        [2, 3]
        [3, 4]
        [4, 5] ]


Example Output

Output 1:

 1
Output 2:

 0


Example Explanation

Explanation 1:

 The given graph contain cycle 1 -> 3 -> 4 -> 1 or the cycle 1 -> 2 -> 4 -> 1
Explanation 2:

 The given graph doesn't contain any cycle.
 */
public class CycleInDirectedGraph {
    public static void main(String[] args) {
        CycleInDirectedGraph cycle = new CycleInDirectedGraph();
       /* int A = 5;
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                                            new ArrayList<>(Arrays.asList(1,2)),
                                            new ArrayList<>(Arrays.asList(4,1)),
                                            new ArrayList<>(Arrays.asList(2,4)),
                                            new ArrayList<>(Arrays.asList(3,4)),
                                            new ArrayList<>(Arrays.asList(5,2)),
                                            new ArrayList<>(Arrays.asList(1,3))
        ));*/
        int A = 5;
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1,2)),
                new ArrayList<>(Arrays.asList(2,3)),
                new ArrayList<>(Arrays.asList(3,4)),
                new ArrayList<>(Arrays.asList(4,5))
        ));
       /* int A = 4;
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 2)),
                new ArrayList<>(Arrays.asList(2, 3)),
                new ArrayList<>(Arrays.asList(4, 3))
        ));*/
        System.out.println("Return 1 if cycle is present else return 0.");
        System.out.println(cycle.checkCycleInGraph(A,arr));

    }

    private int checkCycleInGraph(int A, ArrayList<ArrayList<Integer>> arr) {
        boolean[] visited = new boolean[A+1];
        boolean[] path = new boolean[A+1];
        ArrayList<ArrayList<Integer>> graph = createGraph(A,arr);
        // Check for cycles starting from every node
        for (int i = 1; i <= A; i++) {
            if (!visited[i]) {
                if (isDFSCycle(graph, i, visited, path)) {
                    return 1; // Cycle detected
                }
            }
        }
        return 0;

    }

    private boolean isDFSCycle(ArrayList<ArrayList<Integer>> graph, int src, boolean[] visited,boolean[] path) {

     // Mark the current node as visited
        visited[src] = true;
        path[src] = true;
        // Explore all neighbors
        for(int nbr:graph.get(src)){
            if(path[nbr]){
                return true;
            }
            if(!visited[nbr]){
                if(isDFSCycle(graph,nbr,visited,path))
                    return true;
            }
        }
        // Remove the current node from the current path before backtracking
        path[src] = false;
     return false;
    }

    private ArrayList<ArrayList<Integer>> createGraph(int A, ArrayList<ArrayList<Integer>> arr) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        //initialize adjacency list
        for(int i=0;i<=A;i++){
            graph.add(new ArrayList<>());
        }
        //adding edges into the graph (Direction)
        for(ArrayList<Integer> edge :arr){
            int u = edge.get(0);
            int v = edge.get(1);
            graph.get(u).add(v);
        }
        return graph;
    }
}
