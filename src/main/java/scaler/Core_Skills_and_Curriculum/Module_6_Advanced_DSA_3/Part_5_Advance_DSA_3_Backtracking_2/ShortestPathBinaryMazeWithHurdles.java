package scaler.Core_Skills_and_Curriculum.Module_6_Advanced_DSA_3.Part_5_Advance_DSA_3_Backtracking_2;

import java.util.ArrayList;
import java.util.Arrays;

/*
Q2. Shortest path in a Binary Maze with Hurdles
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given an MxN matrix where each element can either be 0 or 1. We need to find the length of shortest path between a given source cell to a destination cell.

A cell with value 0 denotes that it's a hurdle. The path can only be created out of the cells with values 1.
If NO path exists then print -1.

The matrix A is given as input of size M x N.
The coordinates of Source cell are given by B, C.
The coordinates of Destination cell are given by D, E.



Problem Constraints

1 <= N , M <= 8
0 <= A[i][j] <= 1
0 <= B, C < N
0 <= D, E < M
A[B][C] == A[D][E] == 1


Input Format

First Argument is a 2-D Integer Array denotes the matrix A, of size MxN.
Second Argument is an Integer B, denoting the Source Row Index
Third Argument is an Integer C, denoting the Source Column Index
Fourth Argument is an Integer D, denoting the Destination Row Index
Fifth Argument is an Integer E, denoting the Destination Column Index


Output Format

Output a single integer denoting the length of the minimum distance from Source to destination


Example Input

Input 1 :
A = [[1, 1, 0, 0],
     [0, 1, 1, 0],
     [0, 0, 1, 1],
     [0, 0, 0, 1]]
B = 0, C = 0
D = 3, E = 3
Input 2 :
A = [[1, 1, 1],
     [1, 0, 1],
     [1, 1, 1]]
B = 0, C = 0
D = 0, E = 2
Input 3 :
A = [[1, 0, 1],
     [1, 0, 1],
     [1, 0, 1]]
B = 0, C = 0
D = 0, E = 2



Example Output

Output 1 :
6
Output 2 :
2
Output 3 :
-1


Example Explanation

For Input 1 :
The shortest path is (0,0) -> (0,1) -> (1,1) -> (1,2) -> (2,2) -> (2,3) -> (3,3)
For Input 2 :
The shortest path is (0,0) -> (0,1) -> (0,2)
For Input 3 :
No path exists so we return -1
 */
public class ShortestPathBinaryMazeWithHurdles {
    public static void main(String[] args) {
        ShortestPathBinaryMazeWithHurdles shortestPathBinaryMazeWithHurdles = new ShortestPathBinaryMazeWithHurdles();

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 1, 0, 0)),
                new ArrayList<>(Arrays.asList(0, 1, 1, 0)),
                new ArrayList<>(Arrays.asList(0, 0, 1, 1)),
                new ArrayList<>(Arrays.asList(0, 0, 0, 1))
        ));
        int sr=0,sc=0,dr=3,dc=3;
        System.out.println("Output a single integer denoting the length of the minimum distance from Source to destination");
        System.out.println(shortestPathBinaryMazeWithHurdles.FindShortestPath(arr,sr,sc,dr,dc));
    }
    int ans = Integer.MAX_VALUE;
    private int FindShortestPath(ArrayList<ArrayList<Integer>> arr, int sr, int sc, int dr, int dc) {
        ArrayList<ArrayList<Boolean>> visited = new ArrayList<>();

        for (int i = 0; i < arr.size(); i++) {
            visited.add(new ArrayList<>(Arrays.asList(new Boolean[arr.get(0).size()])));
            for (int j = 0; j < arr.get(0).size(); j++) {
                visited.get(i).set(j, false);
            }
        }
        shortestPath(arr,sr,sc,dr,dc,visited,"");
        return ans==Integer.MAX_VALUE?-1:ans;
    }

    private void shortestPath(ArrayList<ArrayList<Integer>> arr, int sr, int sc, int dr, int dc, ArrayList<ArrayList<Boolean>> visited, String path) {
       if(sr<0 || sc < 0 || sc>arr.size() || sr>=arr.size() || sc>=arr.get(0).size() || arr.get(sr).get(sc)==0 || visited.get(sr).get(sc) == true)
           return;
       if(sr == dr && sc ==dc){
           ans = Math.min(ans,path.length());
           return;
       }
        visited.get(sr).set(sc,true);

        shortestPath(arr,sr+1,sc,dr,dc,visited,path+"D");
        shortestPath(arr,sr,sc+1,dr,dc,visited,path+"R");
        shortestPath(arr,sr-1,sc,dr,dc,visited,path+"U");
        shortestPath(arr,sr,sc-1,dr,dc,visited,path+"L");
        visited.get(sr).set(sc,false);
    }
}
