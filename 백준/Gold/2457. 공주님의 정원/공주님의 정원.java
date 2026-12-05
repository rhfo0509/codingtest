import java.io.*;
import java.util.*;

public class Main {
    static int N, cnt, end, maxEnd;
    static int[] days = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};
    static int START = 60, END = 335;
    static class Date implements Comparable<Date> {
        int start;
        int end;
        Date(int start, int end) {
            this.start = start;
            this.end = end;
        }
        @Override
        public int compareTo(Date o) {
            if (this.start == o.start) {
                return Integer.compare(this.end, o.end);
            }
            return Integer.compare(this.start, o.start);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        List<Date> arr = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int start = days[Integer.parseInt(st.nextToken()) - 1] + Integer.parseInt(st.nextToken());
            int end = days[Integer.parseInt(st.nextToken()) - 1] + Integer.parseInt(st.nextToken());
            arr.add(new Date(start, end));
        }
        Collections.sort(arr);

        cnt = 0;
        end = START;
        maxEnd = START;
        for (int i = 0; i < N; i++) {
            Date cur = arr.get(i);
            int cStart = cur.start;
            int cEnd = cur.end;
            if (maxEnd >= END) break;
            if (cEnd < START) continue;
            if (end < cStart) {
                cnt++;
                end = maxEnd;
                if (end < cStart) {
                    break;
                }
            }
            maxEnd = Math.max(maxEnd, cEnd);
            /*
             4
             2 28 4 1
             3 1 5 1
             3 2 6 1
             3 3 12 1
            */
        }
        if (maxEnd >= END) cnt++;
        if (maxEnd < END) System.out.print(0);
        else System.out.print(cnt);
    }
}