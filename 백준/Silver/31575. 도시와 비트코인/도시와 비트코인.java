import java.io.*;
import java.util.*;

public class Main {
    static int N, M;
    static int[][] grid;
    static boolean[][] visited;
    static class Point {
        int x;
        int y;
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    static int[] dx = {1, 0};
    static int[] dy = {0, 1};
    static Deque<Point> q;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        grid = new int[M][N];
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        visited = new boolean[M][N];
        System.out.print(bfs());
    }
    static String bfs() {
        q = new ArrayDeque<>();
        q.offer(new Point(0, 0));
        visited[0][0] = true;
        while (!q.isEmpty()) {
            Point cur = q.poll();
            if (cur.x == M - 1 && cur.y == N - 1) {
                return "Yes";
            }
            for (int i = 0; i < 2; i++) {
                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];
                if (nx < 0 || nx >= M || ny < 0 || ny >= N || visited[nx][ny] || grid[nx][ny] == 0) {
                    continue;
                }
                q.offer(new Point(nx, ny));
                visited[nx][ny] = true;
            }
        }
        return "No";
    }
}