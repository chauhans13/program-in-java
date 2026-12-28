package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_12_Advance_DSA_4_Graphs3MSTPrimsAlgoAndDijkstraAlgo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/*
Q2. Dijkstra
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a weighted undirected graph having A nodes and M weighted edges, and a source node C.

You have to find an integer array D of size A such that:

D[i]: Shortest distance from the C node to node i.
If node i is not reachable from C then -1.
Note:

There are no self-loops in the graph.
There are no multiple edges between two pairs of vertices.
The graph may or may not be connected.
Nodes are numbered from 0 to A-1.
Your solution will run on multiple test cases. If you are using global variables, make sure to clear them.



Problem Constraints

1 <= A <= 1e5

0 <= B[i][0],B[i][1] < A

0 <= B[i][2] <= 1e3

0 <= C < A



Input Format

The first argument is an integer A, representing the number of nodes in the graph.
The second argument is a matrix B of size M x 3, where each row represents an edge in the graph. The three columns of each row denote the source node B[i][0], the destination node B[i][1], and the weight of the edge B[i][2].
The third argument is an integer C, representing the source node for which the shortest distance to all other nodes needs to be found.


Output Format

Return the integer array D.



Example Input

Input 1:

A = 6
B = [   [0, 4, 9]
        [3, 4, 6]
        [1, 2, 1]
        [2, 5, 1]
        [2, 4, 5]
        [0, 3, 7]
        [0, 1, 1]
        [4, 5, 7]
        [0, 5, 1] ]
C = 4
Input 2:

A = 5
B = [   [0, 3, 4]
        [2, 3, 3]
        [0, 1, 9]
        [3, 4, 10]
        [1, 3, 8]  ]
C = 4


Example Output

Output 1:

D = [7, 6, 5, 6, 0, 6]
Output 2:

D = [14, 18, 13, 10, 0]


Example Explanation

Explanation 1:

 All Paths can be considered from the node C to get shortest path
Explanation 2:

 All Paths can be considered from the node C to get shortest path
 */
public class Dijkstra {
    public static void main(String[] args) {
        Dijkstra dijkstra = new Dijkstra();
        int A = 6;
        ArrayList<ArrayList<Integer>> B = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 4, 9)),
                new ArrayList<>(Arrays.asList(3, 4, 6)),
                new ArrayList<>(Arrays.asList(1, 2, 1)),
                new ArrayList<>(Arrays.asList(2, 5, 1)),
                new ArrayList<>(Arrays.asList(2, 4, 5)),
                new ArrayList<>(Arrays.asList(0, 3, 7)),
                new ArrayList<>(Arrays.asList(0, 1, 1)),
                new ArrayList<>(Arrays.asList(4, 5, 7)),
                new ArrayList<>(Arrays.asList(0, 5, 1))
        ));
        int C = 4;
        System.out.println("Return the integer array D.\n");
        System.out.println(Arrays.toString(dijkstra.dijkstraAlgo(A,B,C)));
    }

    private int[] dijkstraAlgo(int A, ArrayList<ArrayList<Integer>> B, int C) {
        ArrayList<ArrayList<Pair>> graph = createGraph(A, B);
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.weight));
        int[] distance = new int[A];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[C] = 0;
        pq.add(new Pair(C, 0));

        while (!pq.isEmpty()) {
            Pair current = pq.poll();
            int currentNode = current.node;
            int currentWeight = current.weight;

            if (currentWeight > distance[currentNode])
                continue;

            for (Pair np : graph.get(currentNode)) {
                int newDistance = currentWeight + np.weight;
                if (newDistance < distance[np.node]) {
                    distance[np.node] = newDistance;
                    pq.add(new Pair(np.node, newDistance));
                }
            }
        }

        // Convert unreachable nodes (-1 for nodes still at Integer.MAX_VALUE)
        for (int i = 0; i < A; i++) {
            if (distance[i] == Integer.MAX_VALUE) {
                distance[i] = -1;
            }
        }

        return distance;
    }

    private ArrayList<ArrayList<Pair>> createGraph(int A, ArrayList<ArrayList<Integer>> B) {
        ArrayList<ArrayList<Pair>> graph = new ArrayList<>();
        for(int i=0;i<A;i++){
            graph.add(new ArrayList<>());
        }
        for(ArrayList<Integer> edges:B){
            int u = edges.get(0);
            int v = edges.get(1);
            int weight = edges.get(2);
            graph.get(u).add(new Pair(v,weight));
            graph.get(v).add(new Pair(u,weight));
        }
        return graph;
    }
}
