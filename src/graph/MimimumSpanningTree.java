package graph;

public class MimimumSpanningTree {
    static void prim(int[][] graph, int v) {

        int[] key = new int[v];
        boolean[] mst = new boolean[v];

        for (int i = 0; i < v; i++)
            key[i] = Integer.MAX_VALUE;

        key[0] = 0;

        int totalWeight = 0;

        for (int count = 0; count < v; count++) {

            int min = Integer.MAX_VALUE;
            int u = -1;

            for (int i = 0; i < v; i++) {
                if (!mst[i] && key[i] < min) {
                    min = key[i];
                    u = i;
                }
            }

            if (u == -1) {
                System.out.println("Graph disconnected");
                return;
            }

            mst[u] = true;
            totalWeight += key[u];

            for (int i = 0; i < v; i++) {

                if (graph[u][i] > 0 && !mst[i] && graph[u][i] < key[i]) {

                    key[i] = graph[u][i];
                }
            }
        }

        System.out.println("MST Weight: " + totalWeight);
    }

    public static void main(String[] args) {

        int v = 4;

        int[][] graph = new int[v][v];

        graph[0][1] = graph[1][0] = 10;
        graph[0][2] = graph[2][0] = 6;
        graph[0][3] = graph[3][0] = 5;
        graph[1][3] = graph[3][1] = 15;
        graph[2][3] = graph[3][2] = 4;

        prim(graph, v);
    }
}
