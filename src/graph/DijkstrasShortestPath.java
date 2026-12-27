package graph;

public class DijkstrasShortestPath {
    static void dijkstra(int[][] graph, int source, int v) {
        int[] dist = new int[v];
        boolean[] visited = new boolean[v];

        for (int i = 0; i < v; i++) {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[source] = 0;

        for (int count = 0; count < v - 1; count++) {
            int min = Integer.MAX_VALUE;
            int u = -1;

            for (int i = 0; i < v; i++) {
                if (!visited[i] && dist[i] < min) {
                    min = dist[i];
                    u = i;
                }
            }

            if (u == -1) break;

            visited[u] = true;

            for (int i = 0; i < v; i++) {

                if (!visited[i] && graph[u][i] > 0 && dist[u] != Integer.MAX_VALUE && dist[u] + graph[u][i] < dist[i]) {

                    dist[i] = dist[u] + graph[u][i];
                }
            }
        }

        System.out.println("Shortest Distances:");

        for (int i = 0; i < v; i++) {
            System.out.println(source + " to " + i + " = " + dist[i]);
        }
    }

    public static void main(String[] args) {

        int v = 5;

        int[][] graph = new int[v][v];

        graph[0][1] = graph[1][0] = 2;
        graph[0][2] = graph[2][0] = 4;
        graph[1][2] = graph[2][1] = 1;
        graph[1][3] = graph[3][1] = 7;
        graph[2][4] = graph[4][2] = 3;
        graph[3][4] = graph[4][3] = 1;

        dijkstra(graph, 0, v);
    }
}

