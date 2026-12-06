public class BFS {import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    public static void bfs(int[][] graph, int n) {
        boolean[] visited = new boolean[n + 1];
        Queue<Integer> queue = new LinkedList<>();

        // 시작점(정점 1)을 방문 표시하고 큐에 넣는다
        queue.add(1);
        visited[1] = true;
        System.out.print(1);

        while (!queue.isEmpty()) {
            // 큐에서 가장 먼저 들어온 정점을 꺼낸다
            int current = queue.poll();

            // 인접하고 아직 방문하지 않은 정점을 번호순으로 모두 방문한다
            for (int i = 1; i <= n; i++) {
                if (graph[current][i] == 1 && !visited[i]) {
                    queue.add(i);
                    visited[i] = true;
                    System.out.print(" – " + i);
                }
            }
        }
        System.out.println();
    }
}
}
