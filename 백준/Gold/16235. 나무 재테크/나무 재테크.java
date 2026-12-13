import java.io.*;
import java.util.*;

public class Main {
    static int N, M, K;
    // A:추가할 양분, B:죽은 나무의 양분, C:현재 양분
    static int[][] A, B, C;
    static int[] dx = {-1, -1, -1, 0, 1, 1, 1, 0};
    static int[] dy = {-1, 0, 1, 1, 1, 0, -1, -1};
    static class Tree implements Comparable<Tree> {
        int x;
        int y;
        int age;
        Tree(int x, int y, int age) {
            this.x = x;
            this.y = y;
            this.age = age;
        }
        @Override
        public int compareTo(Tree t) {
            return Integer.compare(this.age, t.age);
        }
    }
    static PriorityQueue<Tree> pq;
    static Deque<Tree> q;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        A = new int[N][N];
        B = new int[N][N];
        C = new int[N][N];
        pq = new PriorityQueue<>();
        q = new ArrayDeque<>();
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                A[i][j] = Integer.parseInt(st.nextToken());
                C[i][j] = 5;
            }
        }
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;
            int age = Integer.parseInt(st.nextToken());
            pq.offer(new Tree(x, y, age));
        }
        for (int i = 0; i < K; i++) {
            spring();
            summer();
            fall();
            winter();
        }
        System.out.print(pq.size());
    }
    static void spring() {
        while (!pq.isEmpty()) {
            Tree cur = pq.poll();
            C[cur.x][cur.y] -= cur.age;
            if (C[cur.x][cur.y] < 0) {
                C[cur.x][cur.y] += cur.age;
                B[cur.x][cur.y] += cur.age / 2;
            } else {
                q.offer(new Tree(cur.x, cur.y, cur.age + 1));
            }
        }
        while (!q.isEmpty()) {
            pq.offer(q.poll());
        }
    }
    static void summer() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                C[i][j] += B[i][j];
                B[i][j] = 0;
            }
        }
    }
    static void fall() {
        while (!pq.isEmpty()) {
            Tree cur = pq.poll();
            if (cur.age % 5 == 0) {
                for (int i = 0; i < 8; i++) {
                    int nx = cur.x + dx[i];
                    int ny = cur.y + dy[i];
                    if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                    q.offer(new Tree(nx, ny, 1));
                }
            }
            q.offer(cur);
        }
        while (!q.isEmpty()) {
            pq.offer(q.poll());
        }
    }
    static void winter() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                C[i][j] += A[i][j];
            }
        }
    }
}