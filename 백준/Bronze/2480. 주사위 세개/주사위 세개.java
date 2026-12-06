import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        if (a == b && b == c) {
            System.out.print(10000 + a * 1000);
        } else if (a != b && b != c && c != a) {
            int mx = Math.max(a, Math.max(b, c));
            System.out.print(mx * 100);
        } else {
            if (a == b || a == c) System.out.print(1000 + a * 100);
            else System.out.print(1000 + b * 100);
        }

    }
}