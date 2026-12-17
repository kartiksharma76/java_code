package graph;

public class BreadthFirstSearch {
    static void BFS(int[][] graph, int start, int v) {

        boolean[] visited = new boolean[v];
        int[] queue = new int[v];

        int front = 0, rear = 0;

        visited[start] = true;
        queue[rear++] = start;

        while (front < rear) {
            int node = queue[front++];
            System.out.print(node + " ");
            for (int i = 0; i < v; i++) {
                if (graph[node][i] == 1 && !visited[i]) {

                    visited[i] = true;
                    queue[rear++] = i;
                }
            }
        }
    }

    public static void main(String[] args) {
        int v = 5;
        int[][] graph = new int[v][v];
        graph[0][1] = graph[1][0] = 1;
        graph[0][2] = graph[2][0] = 1;
        graph[1][3] = graph[3][1] = 1;
        graph[2][4] = graph[4][2] = 1;

        BFS(graph, 0, v);
    }

}
