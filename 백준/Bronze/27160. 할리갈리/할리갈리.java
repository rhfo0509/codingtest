import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static String res;
    static HashMap<String, Integer> map;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            String name = st.nextToken();
            int cnt = Integer.parseInt(st.nextToken());
            map.put(name, map.getOrDefault(name, 0) + cnt);
        }
        res = "NO";
        for (String name : map.keySet()) {
            if (map.get(name) == 5) {
                res = "YES";
            }
        }
        System.out.println(res);
    }
}