import java.io.*;
import java.util.*;

public class Main {
    static int N, M, k;
    static class Shark {
        int num;
        int dir;
        Shark(int num, int dir) {
            this.num = num;
            this.dir = dir;
        }
    }
    static class Smell {
        int num;
        int remain;
        Smell(int num, int remain) {
            this.num = num;
            this.remain = remain;
        }
    }
    static Shark[][] grid1;
    static Smell[][] grid2;
    static Shark[][] tmp;
    static int[][][] priority;
    static int[] arr;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        grid1 = new Shark[N][N];
        grid2 = new Smell[N][N];
        priority = new int[M + 1][4][4];
        arr = new int[M + 1];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                int num = Integer.parseInt(st.nextToken());
                if (num > 0) {
                    grid1[i][j] = new Shark(num, -1);
                    grid2[i][j] = new Smell(num, k);
                }
            }
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= M; i++) {
            arr[i] = Integer.parseInt(st.nextToken()) - 1;
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (grid1[i][j] != null) {
                    grid1[i][j].dir = arr[grid1[i][j].num];
                }
            }
        }
        for (int a = 1; a <= M; a++) {
            for (int b = 0; b < 4; b++) {
                st = new StringTokenizer(br.readLine());
                for (int c = 0; c < 4; c++) {
                    priority[a][b][c] = Integer.parseInt(st.nextToken()) - 1;
                }
            }
        }

        for (int t = 1; t <= 1000; t++) {
            tmp = new Shark[N][N];
            // 1. 상어 먼저 이동
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (grid1[i][j] != null) {
                        // 1. 상어 먼저 이동
                        moveShark(i, j);
                    }
                }
            }
            // 2. 냄새 -1 감소 / 이동한 상어의 위치에는 냄새 생성
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (grid2[i][j] != null) {
                        if (grid2[i][j].remain == 1) {
                            grid2[i][j] = null;
                        } else {
                            grid2[i][j].remain -= 1;
                        }
                    }
                    if (tmp[i][j] != null) {
                        grid2[i][j] = new Smell(tmp[i][j].num, k);
                        grid1[i][j] = tmp[i][j];
                    } else {
                        grid1[i][j] = null;
                    }
                }
            }
            if (M == 1) {
                System.out.print(t);
                break;
            }
        }
        if (M > 1) {
            System.out.print(-1);
        }

    }
    static void moveShark(int x, int y) {
        int num = grid1[x][y].num;
        int dir = grid1[x][y].dir;
        for (int i = 0; i < 4; i++) {
            int d = priority[num][dir][i];
            int nx = x + dx[d];
            int ny = y + dy[d];
            if (nx < 0 || nx >= N || ny < 0 || ny >= N || grid2[nx][ny] != null) continue;

            // 이미 와 있는 상어가 있다면...
            if (tmp[nx][ny] != null) {
                M--;
                // 그리고 그 상어가 우선순위가 더 높다면...
                if (num > tmp[nx][ny].num) return;
            }
            tmp[nx][ny] = grid1[x][y];
            tmp[nx][ny].dir = d;
            // 빈칸이 없을 때의 for문을 거치지 않고 return
            return;
        }
        for (int i = 0; i < 4; i++) {
            int d = priority[num][dir][i];
            int nx = x + dx[d];
            int ny = y + dy[d];
            if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
            // 내 냄새라면...
            if (grid2[nx][ny].num == num) {
                tmp[nx][ny] = grid1[x][y];
                tmp[nx][ny].dir = d;
                break;
            }
        }
    }
}