package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_10_Advance_DSA_4_Graphs1IntroductionDFSAndCycleDetection;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Path in Directed Graph
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an directed graph having A nodes labelled from 1 to A containing M edges given by matrix B of size M x 2such that there is a edge directed from node

B[i][0] to node B[i][1].

Find whether a path exists from node 1 to node A.

Return 1 if path exists else return 0.

NOTE:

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

Return 1 if path exists between node 1 to node A else return 0.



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

 0
Output 2:

 1


Example Explanation

Explanation 1:

 The given doens't contain any path from node 1 to node 5 so we will return 0.
Explanation 2:

 Path from node1 to node 5 is ( 1 -> 2 -> 3 -> 4 -> 5 ) so we will return 1.
 */
public class PathDirectedGraph {

    public static void main(String[] args) {
        PathDirectedGraph directedGraph = new PathDirectedGraph();
        /*int A = 5;
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                                            new ArrayList<>(Arrays.asList(1,2)),
                                            new ArrayList<>(Arrays.asList(4,1)),
                                            new ArrayList<>(Arrays.asList(2,4)),
                                            new ArrayList<>(Arrays.asList(3,4)),
                                            new ArrayList<>(Arrays.asList(5,2)),
                                            new ArrayList<>(Arrays.asList(1,3))
        ));*/
        /*int A = 5;
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1,2)),
                new ArrayList<>(Arrays.asList(2,3)),
                new ArrayList<>(Arrays.asList(3,4)),
                new ArrayList<>(Arrays.asList(4,5))
        ));*/
        // Test case
        int A = 4;
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 2)),
                new ArrayList<>(Arrays.asList(2, 3)),
                new ArrayList<>(Arrays.asList(4, 3))
        ));
        System.out.println("Return 1 if path exists between node 1 to node A else return 0.");
        System.out.println(directedGraph.findPath(A,arr));
    }


    private int findPath(int A, ArrayList<ArrayList<Integer>> B) {
        boolean[] visited = new boolean[A+1];
        ArrayList<ArrayList<Integer>> graph = createGraph(A,B);
        return dfs(graph,1,A,visited)?1:0;

    }

    private ArrayList<ArrayList<Integer>> createGraph(int A, ArrayList<ArrayList<Integer>> B) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        // Initialize adjacency list
        for (int i = 0; i <= A; i++) {
            graph.add(new ArrayList<>());
        }
        // Add edges to the graph (directed)
        for(ArrayList<Integer> edge : B){
            int u = edge.get(0);
            int v = edge.get(1);
            graph.get(u).add(v);

        }
        return graph;
    }

    private boolean dfs(ArrayList<ArrayList<Integer>> graph, int src,int target, boolean[] visited) {
        // If the source equals the target, path exists
        if(src == target) return true;
        // Mark the current node as visited
        visited[src] = true;
        // Traverse neighbors
        for(int nbr:graph.get(src)){
            if(!visited[nbr]) {
               if(dfs(graph, nbr,target, visited))
                    return true;
            }
        }
        return false;
    }
}
