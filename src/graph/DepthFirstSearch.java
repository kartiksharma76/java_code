package graph;

public class DepthFirstSearch {
    static  void DFS(int[][] graph, int node,boolean[] visited, int v){
        visited[node] = true;
        System.out.print(node + " ");
        for (int i = 0; i<v; i++){
            if (graph[node][i] == 1 && !visited[i]){
                DFS(graph, i, visited, v);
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

        boolean[] visited = new boolean[v];
        DFS(graph, 0, visited, v);
    }
}
