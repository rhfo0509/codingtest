import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 100_000);
        dp[0] = 0;
        if (n >= 1) {
            dp[1] = 1;
        }
        if (n >= 2) {
            dp[2] = 1;
        }
        for (int i = 3; i <= n; i++) {
            if (i - 1 >= 0) {
                dp[i] = Math.min(dp[i], dp[i - 1] + 1);
            }
            if (i - 2 >= 0) {
                dp[i] = Math.min(dp[i], dp[i - 2] + 1);
            }
            if (i - 5 >= 0) {
                dp[i] = Math.min(dp[i], dp[i - 5] + 1);
            }
            if (i - 7 >= 0) {
                dp[i] = Math.min(dp[i], dp[i - 7] + 1);
            }
        }
        System.out.print(dp[n]);
    }
}