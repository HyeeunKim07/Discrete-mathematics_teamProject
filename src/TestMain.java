import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TestMain {
    private static File getInputFile(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        if (file.isFile()) {
            return file;
        }
        file = new File("res", fileName);
        if (file.isFile()) {
            return file;
        }
        throw new FileNotFoundException(fileName + " 파일을 찾을 수 없습니다.");
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(getInputFile("input1.txt"));
        int graphNumber = 1;
        System.out.println("1. 그래프 탐방 수행 결과");
        while (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            scanner.nextLine();
            int[][] graph = new int[n + 1][n + 1];

            // 인접 행렬 생성
            for (int i = 1; i <= n; i++) {
                String line = scanner.nextLine();
                while (line.trim().isEmpty()) {
                    line = scanner.nextLine();
                }
                Scanner lineScanner = new Scanner(line);
                int vertex = lineScanner.nextInt();
                while (lineScanner.hasNextInt()) {
                    int adjacent = lineScanner.nextInt();
                    graph[vertex][adjacent] = 1;
                }
                lineScanner.close();
            }

            System.out.println("\n그래프 [" + graphNumber + "]");
            System.out.println("----------------------------");

            System.out.println("깊이 우선 탐색");
            DFS.dfs(graph, n);

            System.out.println("너비 우선 탐색");
            BFS.bfs(graph, n);

            System.out.println("============================");

            graphNumber++;
        }
        scanner.close();

        Scanner scanner2 = new Scanner(getInputFile("input2.txt"));
        graphNumber = 1;
        System.out.println("\n2. 최단 경로 구하기 수행 결과");
        while (scanner2.hasNextInt()) {
            int n = scanner2.nextInt();
            scanner2.nextLine();
            int[][] weightGraph = new int[n + 1][n + 1];
            for (int i = 1; i <= n; i++) {
                String line = scanner2.nextLine();
                while (line.trim().isEmpty()) {
                    line = scanner2.nextLine();
                }
                Scanner lineScanner = new Scanner(line);
                int vertex = lineScanner.nextInt();
                while (lineScanner.hasNextInt()) {
                    int adjacent = lineScanner.nextInt();
                    int weight = lineScanner.nextInt();
                    weightGraph[vertex][adjacent] = weight;
                }
                lineScanner.close();
            }

            System.out.println("\n그래프 [" + graphNumber + "]");
            System.out.println("----------------------------");

            Dijkstra.dijkstra(weightGraph, n);

            System.out.println("=========================");

            graphNumber++;
        }
        scanner2.close();
    }
}
