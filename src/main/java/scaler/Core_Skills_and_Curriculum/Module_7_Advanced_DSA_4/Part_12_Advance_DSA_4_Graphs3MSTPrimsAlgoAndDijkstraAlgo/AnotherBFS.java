package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_12_Advance_DSA_4_Graphs3MSTPrimsAlgoAndDijkstraAlgo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/*
Q3. Another BFS
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a weighted undirected graph having A nodes, a source node C and destination node D.

Find the shortest distance from C to D and if it is impossible to reach node D from C then return -1.

You are expected to do it in Time Complexity of O(A + M).

Note:

There are no self-loops in the graph.

No multiple edges between two pair of vertices.

The graph may or may not be connected.

Nodes are Numbered from 0 to A-1.

Your solution will run on multiple testcases. If you are using global variables make sure to clear them.



Problem Constraints

1 <= A <= 105

0 <= B[i][0], B[i][1] < A

1 <= B[i][2] <= 2

0 <= C < A

0 <= D < A



Input Format

The first argument given is an integer A, representing the number of nodes.

The second argument given is the matrix B, where B[i][0] and B[i][1] are connected through an edge of weight B[i][2].

The third argument given is an integer C, representing the source node.

The fourth argument is an integer D, representing the destination node.

Note: B[i][2] will be either 1 or 2.



Output Format

Return the shortest distance from C to D. If it is impossible to reach node D from C then return -1.



Example Input

Input 1:


A = 6
B = [   [2, 5, 1]
        [1, 3, 1]
        [0, 5, 2]
        [0, 2, 2]
        [1, 4, 1]
        [0, 1, 1] ]
C = 3
D = 2
Input 2:

A = 2
B = [   [0, 1, 1]
    ]
C = 0
D = 1


Example Output

Output 1:

 4
Output 2:

 1


Example Explanation

Explanation 1:

The path to be followed will be:
    3 -> 1 (Edge weight : 1)
    1 -> 0 (Edge weight : 1)
    0 -> 2 (Edge weight : 2)
Total length of path = 1 + 1 + 2 = 4.
Explanation 2:

 Path will be 0-> 1.


Expected Output
Provide sample input and click run to see the correct output for the provided input. Use this to improve your problem understanding and test edge cases
 */
public class AnotherBFS {
    public static void main(String[] args) {
        AnotherBFS anotherBFS = new AnotherBFS();
        /*int A = 6;
        ArrayList<ArrayList<Integer>> B = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(2, 5, 1)),
                new ArrayList<>(Arrays.asList(1, 3, 1)),
                new ArrayList<>(Arrays.asList(0, 5, 2)),
                new ArrayList<>(Arrays.asList(0, 2, 2)),
                new ArrayList<>(Arrays.asList(1, 4, 1)),
                new ArrayList<>(Arrays.asList(0, 1, 1))
        ));
        int C = 3;
        int D = 2;*/
        //[[0,2,1],[0,4,2],[1,3,1],[1,4,1],[0,1,1],[2,4,1],[3,4,2],[1,2,1]]
        int A = 5;
        ArrayList<ArrayList<Integer>> B = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0,2,1)),
                new ArrayList<>(Arrays.asList(0,4,2)),
                new ArrayList<>(Arrays.asList(1,3,1)),
                new ArrayList<>(Arrays.asList(1,4,1)),
                new ArrayList<>(Arrays.asList(0,1,1)),
                new ArrayList<>(Arrays.asList(2,4,1)),
                new ArrayList<>(Arrays.asList(3,4,2)),
                new ArrayList<>(Arrays.asList(1,2,1))
        ));
        int C = 1;
        int D = 3;
        System.out.println("Return the shortest distance from C to D. If it is impossible to reach node D from C then return -1.");
        System.out.println(anotherBFS.findShortestDistanceFromSRCToDestination(A,B,C,D));
    }

    private int findShortestDistanceFromSRCToDestination(int A, ArrayList<ArrayList<Integer>> B, int C, int D) {
        ArrayList<ArrayList<Pair>> graph = createGraph(A, B);
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->a.weight - b.weight);
        int[] distance = new int[A];
        Arrays.fill(distance,Integer.MAX_VALUE);
        distance[C] = 0;
        /*for(Pair pair:graph.get(C)){
            pq.add(pair);
        }*/
        pq.add(new Pair(C, 0));
        while (!pq.isEmpty()){
            Pair current = pq.poll();
            int currentNode = current.node;
            int currentWeight = current.weight;
            if (currentWeight > distance[currentNode]) continue;
            for(Pair np: graph.get(currentNode)){
                int newDist = currentWeight + np.weight;
                if (newDist < distance[np.node]) {
                    distance[np.node] = newDist;
                    pq.add(new Pair(np.node, newDist));
                }
            }
        }
        return distance[D] == Integer.MAX_VALUE ? -1 : distance[D];
    }
    private ArrayList<ArrayList<Pair>> createGraph(int distributionCenter, ArrayList<ArrayList<Integer>> distances) {
        ArrayList<ArrayList<Pair>> gp = new ArrayList<>();
        for(int i=0;i<distributionCenter;i++){
            gp.add(new ArrayList<>());
        }
        for(ArrayList<Integer> dis:distances){
            int u = dis.get(0);
            int v = dis.get(1);
            int weight = dis.get(2);
            gp.get(u).add(new Pair(v,weight));
            gp.get(v).add(new Pair(u,weight));

        }
        return gp;
    }
}
class Pair{
    int node;
    int weight;
    Pair(int node, int weight){
        this.node = node;
        this.weight = weight;
    }
}
