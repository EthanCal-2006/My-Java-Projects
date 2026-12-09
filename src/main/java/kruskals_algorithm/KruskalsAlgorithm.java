package kruskals_algorithm;

import java.util.*;

public class KruskalsAlgorithm {
    public static int INF = Integer.MAX_VALUE;
    static void main(String[] args) {
        /*int[][] graph = {
                {0, INF, 3, 2, INF, INF, 7, INF, INF},
                {INF, 0, 3, 1, 2, INF, INF, 5, INF},
                {3, 3, 0, INF, INF, INF, 1, INF, INF},
                {2, 1, INF, 0, INF, 5, INF, INF, INF},
                {INF, 2, INF, INF, 0, 2, INF, INF, INF},
                {INF, INF, INF, 5, 2, 0, INF, INF, 4},
                {7, INF, 1, INF, INF, INF, 0, INF, 2},
                {INF, 5, INF, INF, INF, INF, INF, 0, 3},
                {INF, INF, INF, INF, INF, 4, 2, 3, 0}
        }; */

        HashMap<String, Integer> graphMap = new LinkedHashMap<>();
        graphMap.put("1-3", 1);
        graphMap.put("2-6", 1);
        graphMap.put("0-3", 2);
        graphMap.put("1-4", 2);
        graphMap.put("4-5", 2);
        graphMap.put("6-8", 2);
        graphMap.put("1-2", 3);
        graphMap.put("0-2", 3);
        graphMap.put("7-8", 3);
        graphMap.put("5-8", 4);
        graphMap.put("1-7", 5);
        graphMap.put("3-5", 5);
        graphMap.put("0-6", 7);

        ArrayList<String> mst = new ArrayList<>();

        UnionFind uf = new UnionFind(9);

        int total = 0;
        for(Map.Entry<String, Integer> entry : graphMap.entrySet()) {
            String[] parts = entry.getKey().split("-");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            int w = entry.getValue();

            if(uf.find(u) != uf.find(v)) {
                uf.union(u, v);
                mst.add(entry.getKey());
                total += entry.getValue();
            }

            if(mst.size() == 8) break;
        }

        System.out.println(mst);
        System.out.println("Total minimum cost: " + total);


    }
}
