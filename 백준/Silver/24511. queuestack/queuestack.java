import java.io.*;
import java.util.*;

public class Main {
    static int N, M, idx;
    static int[] arr, stat;
    static Deque<Integer> q;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        arr = new int[N];
        stat = new int[N];
        q = new ArrayDeque<>();
        idx = -1;
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            stat[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            if (stat[i] == 0) {
                q.offer(arr[i]);
            }
        }
        M = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < M; i++) {
            int num = Integer.parseInt(st.nextToken());
            if (!q.isEmpty()) {
                int tmp = q.pollLast();
                q.offerFirst(num);
                num = tmp;
            }
            sb.append(num).append(" ");
        }
        System.out.print(sb);
    }
}