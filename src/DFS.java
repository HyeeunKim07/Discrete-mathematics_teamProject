import java.util.Stack;

public class DFS {
    public static void dfs(int[][] graph, int n) {
        boolean[] visited = new boolean[n + 1];
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        visited[1] = true;
        System.out.print(1);

        while (!stack.isEmpty()) {
            int current = stack.peek();
            boolean found = false;
            for (int i = 1; i <= n; i++) {
                if (graph[current][i] == 1 && !visited[i]) {
                    stack.push(i);
                    visited[i] = true;
                    System.out.print(" – " + i);
                    found = true;
                    break;
                }
            }
            if (!found) {
                stack.pop();
            }
        }
        System.out.println();
    }
}