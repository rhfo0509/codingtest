import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static long[] dp;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        dp = new long[N + 1];
        if (N % 2 != 0) {
            System.out.print(0);
            return;
        }
        dp[2] = 3;

        // dp[4], dp[6], dp[8] 마다 특이 케이스 2개씩 생김
        for (int i = 4; i <= N; i += 2) {
            dp[i] += 2;
            dp[i] += 3 * dp[i - 2];
            for (int j = 4; j < i; j++) {
                dp[i] += 2 * dp[i - j];
            }
        }

        System.out.print(dp[N]);
    }
}