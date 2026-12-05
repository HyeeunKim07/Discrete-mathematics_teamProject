public class Dijkstra {
    public static void dijkstra(int[][] graph, int n) {
        final int INF = Integer.MAX_VALUE;
        int start = 1;

        int[] dist = new int[n + 1];
        int[] prev = new int[n + 1];
        boolean[] done = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {
            dist[i] = INF;
            prev[i] = 0;
        }
        dist[start] = 0;

        for (int count = 1; count <= n; count++) {

            int u = -1;
            for (int i = 1; i <= n; i++) {
                if (!done[i] && dist[i] != INF && (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }
            if (u == -1) {
                break;
            }
            done[u] = true;

            for (int v = 1; v <= n; v++) {
                if (graph[u][v] > 0 && !done[v]) {
                    int newDist = dist[u] + graph[u][v];
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        prev[v] = u;
                    }
                }
            }
        }

        System.out.println("시작점: " + start);
        for (int v = 1; v <= n; v++) {
            if (v == start) {
                continue;
            }
            if (dist[v] == INF) {
                System.out.println("정점 [" + v + "]: 경로 없음");
            } else {
                System.out.println("정점 [" + v + "]: " + pathString(prev, v) + ", 길이: " + dist[v]);
            }
        }
    }

    private static String pathString(int[] prev, int v) {
        String path = String.valueOf(v);
        int cur = prev[v];
        while (cur != 0) {
            path = cur + " – " + path;
            cur = prev[cur];
        }
        return path;
    }
}
