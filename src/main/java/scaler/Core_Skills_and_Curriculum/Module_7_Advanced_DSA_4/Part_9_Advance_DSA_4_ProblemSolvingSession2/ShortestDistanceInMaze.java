package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_9_Advance_DSA_4_ProblemSolvingSession2;

import java.util.*;

/*
Q2. Shortest Distance in a Maze
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a matrix of integers A of size N x M describing a maze. The maze consists of empty locations and walls.

1 represents a wall in a matrix and 0 represents an empty location in a wall.

There is a ball trapped in a maze. The ball can go through empty spaces by rolling up, down, left or right, but it won't stop rolling until hitting a wall (maze boundary is also considered as a wall). When the ball stops, it could choose the next direction.

Given two array of integers of size B and C of size 2 denoting the starting and destination position of the ball.

Find the shortest distance for the ball to stop at the destination. The distance is defined by the number of empty spaces traveled by the ball from the starting position (excluded) to the destination (included). If the ball cannot stop at the destination, return -1.



Problem Constraints

2 <= N, M <= 100

0 <= A[i] <= 1

0 <= B[i][0], C[i][0] < N

0 <= B[i][1], C[i][1] < M



Input Format

The first argument given is the integer matrix A.

The second argument given is an array of integer B.

The third argument if an array of integer C.



Output Format

Return a single integer, the minimum distance required to reach destination



Example Input

Input 1:


A = [ [0, 0],
      [0, 0] ]
B = [0, 0]
C = [0, 1]


Input 2:

A = [ [0, 1],
      [1, 0] ]
B = [0, 0]
C = [1, 1]












Example Output

Output 1:


 1


Output 2:

 -1












Example Explanation

Explanation 1:

 Go directly from start to destination in distance 1.
Explanation 2:

 It is impossible to reach the destination from (0, 0) to (1, 1) as there are walls at (1, 0) and (0, 1)


 */
public class ShortestDistanceInMaze {
    public static void main(String[] args) {
        ShortestDistanceInMaze maze = new ShortestDistanceInMaze();
        ArrayList<ArrayList<Integer>> A = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0, 0)),
                new ArrayList<>(Arrays.asList(0,0))
        ));
        ArrayList<Integer> B = new ArrayList<>(Arrays.asList(0, 0));
        ArrayList<Integer> C = new ArrayList<>(Arrays.asList(0, 1));
        System.out.println("Return a single integer, the minimum distance required to reach destination");
        System.out.println(maze.findMinimumDistance(A,B,C));

    }

    private int findMinimumDistance(ArrayList<ArrayList<Integer>> maze, ArrayList<Integer> start, ArrayList<Integer> dest) {

        int n = maze.size();
        int m = maze.get(0).size();
        int[][] distance = new int[n][m];
        for(int[] row:distance){
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        int[][] dirs = {{0,1},{0,-1},{-1,0},{1,0}};
        int startX = start.get(0);
        int startY = start.get(1);
        int destX = dest.get(0);
        int destY = dest.get(1);
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        queue.add(new int[]{0, startX, startY});
        distance[startX][startY] = 0;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int dist = current[0];
            int x = current[1];
            int y = current[2];

            // If we reached the destination, return the distance
            if (x == destX && y == destY) return dist;

            for (int[] dir : dirs) {
                int newX = x, newY = y, count = 0;

                // Roll the ball until it hits a wall or boundary
                while (newX + dir[0] >= 0 && newX + dir[0] < n &&
                        newY + dir[1] >= 0 && newY + dir[1] < m &&
                        maze.get(newX + dir[0]).get(newY + dir[1]) == 0) {
                    newX += dir[0];
                    newY += dir[1];
                    count++;
                }

                // Check if a shorter path is found
                if (dist + count < distance[newX][newY]) {
                    distance[newX][newY] = dist + count;
                    queue.add(new int[]{dist + count, newX, newY});
                }
            }
        }

        return distance[destX][destY] == Integer.MAX_VALUE ? -1 : distance[destX][destY];
    }
}
