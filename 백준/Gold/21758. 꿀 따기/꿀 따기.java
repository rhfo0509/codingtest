import java.io.*;
import java.util.*;

public class Main {
    static int N, res, cur, mx, sum;
    static int[] arr;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        for (int i = 2; i < N; i++) {
            res += arr[i];
        }
        res *= 2;
        cur = res;
        for (int i = 2; i < N; i++) {
            cur += (arr[i - 1] - arr[i]);
            cur -= arr[i];
            res = Math.max(res, cur);
        }
        sum = 0;
        for (int i = N - 3; i >= 0; i--) {
            sum += arr[i];
        }
        sum *= 2;
        res = Math.max(res, sum);
        cur = sum;
        for (int i = N - 3; i >= 0; i--) {
            cur += (arr[i + 1] - arr[i]);
            cur -= arr[i];
            res = Math.max(res, cur);
        }
        sum = 0;
        for (int i = 1; i < N - 1; i++) {
            mx = Math.max(mx, arr[i]);
            sum += arr[i];
        }
        sum += mx;
        System.out.print(Math.max(res, sum));
    }
}