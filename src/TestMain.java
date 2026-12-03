import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TestMain {
    public static void main(String[] args)
            throws FileNotFoundException {

        Scanner scanner = new Scanner(
                new File("res/input1.txt"));

        int graphNumber = 1;

        System.out.println("1. 그래프 탐방 수행 결과");

        while (scanner.hasNextInt()) {

            int n = scanner.nextInt();
            scanner.nextLine();

            int[][] graph = new int[n + 1][n + 1];

            // 인접 행렬 생성
            for (int i = 1; i <= n; i++) {

                String line = scanner.nextLine();
                Scanner lineScanner = new Scanner(line);

                int vertex = lineScanner.nextInt();

                while (lineScanner.hasNextInt()) {
                    int adjacent = lineScanner.nextInt();
                    graph[vertex][adjacent] = 1;
                }

                lineScanner.close();
            }

            // DFS 실행
            System.out.println();
            System.out.println("그래프 [" + graphNumber + "]");
            System.out.println("----------------------------");

            System.out.println("깊이 우선 탐색");
            DFS.dfs(graph, n);

            System.out.println("============================");

            graphNumber++;
        }

        scanner.close();
    }
}