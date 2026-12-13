import java.io.*;
import java.util.*;

public class Main {
    static int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
    static int[] dy = {0, -1, -1, -1, 0, 1, 1, 1};
    static class Fish {
        int x;
        int y;
        int dir;
        Fish(int x, int y, int dir) {
            this.x = x;
            this.y = y;
            this.dir = dir;
        }
    }
    static int[][] grid;
    static Fish[] arr;
    static int score, maxScore;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        grid = new int[4][4];
        // 상어idx:0, 물고기idx:1~16
        // 잡아먹혔으면 null
        arr = new Fish[17];
        for (int i = 0; i < 4; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 4; j++) {
                int num = Integer.parseInt(st.nextToken());
                int dir = Integer.parseInt(st.nextToken()) - 1;
                grid[i][j] = num;
                arr[num] = new Fish(i, j, dir);
            }
        }
        // 1. 상어가 먼저 냠냠
        score += grid[0][0];
        arr[0] = new Fish(0, 0, arr[score].dir);
        arr[grid[0][0]] = null;
        grid[0][0] = 0;
        moveFish(score);
        System.out.print(maxScore);
    }
    static void moveFish(int score) {
        for (int i = 1; i <= 16; i++) {
            Fish cur = arr[i];
            if (cur == null || grid[cur.x][cur.y] == -1) continue;
            for (int d = 0; d < 8; d++) {
                int nx = cur.x + dx[(cur.dir + d) % 8];
                int ny = cur.y + dy[(cur.dir + d) % 8];
                if (nx < 0 || nx >= 4 || ny < 0 || ny >= 4 || grid[nx][ny] == 0) continue;
                if (grid[nx][ny] == -1) {
                    arr[grid[cur.x][cur.y]] = new Fish(nx, ny, (cur.dir + d) % 8);
                    grid[nx][ny] = grid[cur.x][cur.y];
                    grid[cur.x][cur.y] = -1;
                } else {
                    arr[grid[cur.x][cur.y]] = new Fish(nx, ny, (cur.dir + d) % 8);
                    arr[grid[nx][ny]] = new Fish(cur.x, cur.y, arr[grid[nx][ny]].dir);
                    int tmp = grid[nx][ny];
                    grid[nx][ny] = grid[cur.x][cur.y];
                    grid[cur.x][cur.y] = tmp;
                }
                break;
            }
        }
        moveShark(arr[0].x, arr[0].y, score);
    }
    static void moveShark(int x, int y, int score) {
        maxScore = Math.max(maxScore, score);
        Fish shark = arr[grid[x][y]];
        int nx = x + dx[shark.dir];
        int ny = y + dy[shark.dir];
        while (nx >= 0 && nx < 4 && ny >= 0 && ny < 4) {
            if (grid[nx][ny] != -1) {
                int prevNum = grid[nx][ny];
                int[][] prevGrid = new int[4][4];
                for (int i = 0; i < 4; i++) {
                    prevGrid[i] = grid[i].clone();
                }
                Fish[] prevArr = arr.clone();
                score += grid[nx][ny];
                arr[0] = new Fish(nx, ny, arr[grid[nx][ny]].dir);
                arr[grid[nx][ny]] = null;
                grid[nx][ny] = 0;
                grid[x][y] = -1;
                moveFish(score);
                score -= prevNum;
                grid = prevGrid;
                arr = prevArr;
            }
            nx += dx[shark.dir];
            ny += dy[shark.dir];
        }
    }
}