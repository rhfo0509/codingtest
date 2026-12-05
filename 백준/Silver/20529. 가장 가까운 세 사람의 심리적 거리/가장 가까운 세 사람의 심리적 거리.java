import java.io.*;
import java.util.*;

public class Main {
    static int T, N;
    static String[] mbti =
            {"ISTJ", "ISFJ", "INFJ", "INTJ",
            "ISTP", "ISFP", "INFP", "INTP",
            "ESTP", "ESFP", "ENFP", "ENTP",
            "ESTJ", "ESFJ", "ENFJ", "ENTJ"};
    static HashMap<String, Integer> map;
    static class Combination {
        int dist;
        String a, b, c;
        Combination(int dist, String a, String b, String c) {
            this.dist = dist;
            this.a = a;
            this.b = b;
            this.c = c;
        }
    }
    static List<Combination> combinations;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());
        combinations = new ArrayList<>();
        dfs(new ArrayList<>(), 0);
        combinations.sort((a, b) -> a.dist - b.dist);

        for (int i = 0; i < T; i++) {
            N = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            map = new HashMap<>();
            for (int j = 0; j < N; j++) {
                String s = st.nextToken();
                map.put(s, map.getOrDefault(s, 0) + 1);
            }
            for (Combination comb : combinations) {
                int a = map.getOrDefault(comb.a, 0);
                int b = map.getOrDefault(comb.b, 0);
                int c = map.getOrDefault(comb.c, 0);

                if (comb.a.equals(comb.b)) b--;
                if (comb.a.equals(comb.c)) c--;
                if (comb.b.equals(comb.c)) c--;

                if (a > 0 && b > 0 && c > 0) {
                    System.out.println(comb.dist);
                    break;
                }
            }
        }

    }
    static void dfs(List<String> arr, int depth) {
        if (depth == 3) {
            int dist = calculate(arr);
            combinations.add(new Combination(dist, arr.get(0), arr.get(1), arr.get(2)));
            return;
        }
        for (int i = 0; i < 16; i++) {
            arr.add(mbti[i]);
            dfs(arr, depth + 1);
            arr.remove(arr.size() - 1);
        }
    }
    static int calculate(List<String> arr) {
        int dist = 0;
        for (int i = 0; i < 4; i++) {
            if (arr.get(0).charAt(i) != arr.get(1).charAt(i)) dist++;
            if (arr.get(1).charAt(i) != arr.get(2).charAt(i)) dist++;
            if (arr.get(2).charAt(i) != arr.get(0).charAt(i)) dist++;
        }
        return dist;
    }
}