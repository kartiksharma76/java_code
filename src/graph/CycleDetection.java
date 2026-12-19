package graph;

public class CycleDetection {
    static boolean isCycle(int[][] graph, int node, int parent, boolean[] visited, int v) {

        visited[node] = true;

        for (int i = 0; i < v; i++) {
            if (graph[node][i] == 1) {
                if (!visited[i]) {
                    if (isCycle(graph, i, node, visited, v)) return true;
                } else if (i != parent) {
                    return true;
                }
            }

        }
        return false;
    }

    public static void main(String[] args) {
        int v = 4;

        int[][] graph = new int[v][v];

        graph[0][1] = graph[1][0] = 1;
        graph[1][2] = graph[2][1] = 1;
        graph[2][0] = graph[0][2] = 1;
        graph[2][3] = graph[3][2] = 1;

        boolean[] visited = new boolean[v];

        boolean cycle = false;

        for (int i = 0; i < v; i++) {
            if (!visited[i] && isCycle(graph, i, -1, visited, v)) {
                cycle = true;
                break;
            }
        }
        System.out.println("Cycle: " + cycle);
    }
}
