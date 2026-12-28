package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_11_Advance_DSA_4_Graphs2BFSAndMatrixQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/*
Q2. Rotten Oranges
Unsolved
feature icon
Using hints except Complete Solution is Penalty free now
Use Hint
Problem Description

Given a matrix of integers A of size N x M consisting of 0, 1 or 2.

Each cell can have three values:

The value 0 representing an empty cell.

The value 1 representing a fresh orange.

The value 2 representing a rotten orange.

Every minute, any fresh orange that is adjacent (Left, Right, Top, or Bottom) to a rotten orange becomes rotten. Return the minimum number of minutes that must elapse until no cell has a fresh orange. If this is impossible, return -1 instead.

Note: Your solution will run on multiple test cases. If you are using global variables, make sure to clear them.



Problem Constraints

1 <= N, M <= 1000

0 <= A[i][j] <= 2



Input Format

The first argument given is the integer matrix A.



Output Format

Return the minimum number of minutes that must elapse until no cell has a fresh orange.

If this is impossible, return -1 instead.



Example Input

Input 1:


A = [   [2, 1, 1]
        [1, 1, 0]
        [0, 1, 1]   ]


Input 2:



A = [   [2, 1, 1]
        [0, 1, 1]
        [1, 0, 1]   ]








Example Output

Output 1:

 4
Output 2:

 -1


Example Explanation

Explanation 1:

Minute 0: [ [2, 1, 1]
            [1, 1, 0]
            [0, 1, 1] ]
Minute 1: [ [2, 2, 1]
            [2, 1, 0]
            [0, 1, 1] ]
Minute 2: [ [2, 2, 2]
            [2, 2, 0]
            [0, 1, 1] ]
Minute 3: [ [2, 2, 2]
            [2, 2, 0]
            [0, 2, 1] ]
Minute 4: [ [2, 2, 2]
            [2, 2, 0]
            [0, 2, 2] ]
At Minute 4, all the oranges are rotten.
Explanation 2:

The fresh orange at 2nd row and 0th column cannot be rotten, So return -1.
 */
public class RottenOranges {
    public static void main(String[] args) {
        RottenOranges rottenOranges = new RottenOranges();

        /*ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(2, 1, 1)),
                new ArrayList<>(Arrays.asList(1, 1, 0)),
                new ArrayList<>(Arrays.asList(0, 1, 1))

        ));*/
        //[[0,2,1],[2,2,1],[0,1,0],[2,1,1],[0,1,1],[1,2,1]]
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(0,2,1)),
                new ArrayList<>(Arrays.asList(2,2,1)),
                new ArrayList<>(Arrays.asList(0,1,0)),
                new ArrayList<>(Arrays.asList(2,1,1)),
                new ArrayList<>(Arrays.asList(0,1,1)),
                new ArrayList<>(Arrays.asList(1,2,1))

        ));
        //[[2,0,2,2,2,0,2,1,1,0],[0,1,2,0,2,0,0,1,0,1],[0,1,1,1,2,0,1,1,2,1],[2,0,2,0,1,1,2,1,0,1],[1,0,1,1,0,1,2,0,2,2],[0,2,1,1,2,2,0,2,1,2],[2,1,0,2,0,0,0,0,1,1],[2,2,0,2,2,1,1,1,2,2]]
        System.out.println("Return the minimum number of minutes that must elapse until no cell has a fresh orange.\n" +
                "\n" +
                "If this is impossible, return -1 instead.");
        System.out.println(rottenOranges.findMininumNumberOfEatRottenOrange(arr));
    }

    private int findMininumNumberOfEatRottenOrange(ArrayList<ArrayList<Integer>> mat) {
        int[] dx = {-1,0,1,0};
        int[] dy = {0,-1,0,1};
        Queue<Pairs> queue = new LinkedList<>();
        for(int i=0;i<mat.size();i++){
            for(int j=0;j<mat.get(i).size();j++){
                if(mat.get(i).get(j) == 2) {
                    queue.add(new Pairs(i,j));
                }
            }
        }
        int t = 0;
        while (!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                Pairs pair = queue.remove();
                for(int l=0;l<4;l++){
                    int ni = pair.x + dx[l];
                    int ny = pair.y + dy[l];
                    if(ni>=0 && ni<mat.size() && ny>=0 && ny<mat.get(0).size() && mat.get(ni).get(ny) == 1){
                            mat.get(ni).set(ny, 2);
                            queue.add(new Pairs(ni,ny));


                    }
                }
            }
            t++;
        }
        for(int i=0;i<mat.size();i++){
            for(int j=0;j<mat.get(i).size();j++){
                if(mat.get(i).get(j) == 1)
                    return -1;
            }
        }
        return t-1;
    }
}
class Pairs{
    int x;
    int y;
    Pairs(int x, int y){
        this.x = x;
        this.y = y;
    }

}
