package scaler.Core_Skills_and_Curriculum.Module_7_Advanced_DSA_4.Part_11_Advance_DSA_4_Graphs2BFSAndMatrixQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Pair{
    int node; // Current node
    int weight; // Weight of the edge
    Pair(int v, int wt){
        this.node = v;
        this.weight = wt;
    }
}
public class CommutableIslands {
    public static void main(String[] args) {
        CommutableIslands commutableIslands = new CommutableIslands();
        int islands = 4;
        ArrayList<ArrayList<Integer>> briges =  new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, 2, 1)),
                new ArrayList<>(Arrays.asList(2, 3, 4)),
                new ArrayList<>(Arrays.asList(1, 4, 3)),
                new ArrayList<>(Arrays.asList(4, 3, 2)),
                new ArrayList<>(Arrays.asList(1, 3, 10))
        ));

        System.out.println("Return an integer representing the minimal cost required.\n");
        System.out.println(commutableIslands.findTheMiniumCost(islands,briges));
    }

    private int findTheMiniumCost(int islands, ArrayList<ArrayList<Integer>> briges) {
        int ans = 0;
        // Create Graph
        ArrayList<ArrayList<Pair>> graph = createGraph(islands,briges);
        boolean[] visited =  new boolean[islands+1];
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(value -> value.weight));
        ans = calculateMinimumCostUsingMST(graph,pq,visited,ans);
        return ans;
    }

    private int calculateMinimumCostUsingMST(ArrayList<ArrayList<Pair>> graph, PriorityQueue<Pair> pq, boolean[] visited, int ans) {
        visited[1] =true;
        for(Pair np: graph.get(1)){
            pq.add(np);
        }
        //pq.add(new Pair(1,0));
        while (!pq.isEmpty()){
                Pair rp = pq.remove();
                if(visited[rp.node]) continue;
                visited[rp.node] = true;
                ans += rp.weight;
                for(Pair np: graph.get(rp.node)){
                    if(!visited[np.node])
                        pq.add(new Pair(np.node, np.weight));
                }
        }
        for(int i=1;i<visited.length;i++){
            if(!visited[i]) return -1;
        }
        return ans/10^9+7;
    }

    private ArrayList<ArrayList<Pair>> createGraph(int islands, ArrayList<ArrayList<Integer>> briges) {

        ArrayList<ArrayList<Pair>> graph = new ArrayList<>();

        for(int i=0;i<=islands;i++){
            graph.add(new ArrayList<>());
        }
        for(ArrayList<Integer> brige:briges){
                int island1 = brige.get(0);
                int island2 = brige.get(1);
                int wt = brige.get(2);
                graph.get(island1).add(new Pair(island2,wt));
                graph.get(island2).add(new Pair(island1,wt));
        }
        return graph;
    }
}

