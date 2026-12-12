import java.io.*;
import java.util.*;

public class Main {
    static List<HashSet<Integer>> arr1, arr2, arr3;
    static int[][] grid;
    static boolean finished;
    public static void main(String[] args) throws IOException {
        arr1 = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            arr1.add(new HashSet<>());
        }
        arr2 = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            arr2.add(new HashSet<>());
        }
        arr3 = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            arr3.add(new HashSet<>());
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        grid = new int[9][9];
        for (int i = 0; i < 9; i++) {
            String str = br.readLine();
            for (int j = 0; j < 9; j++) {
                int num = str.charAt(j) - '0';
                grid[i][j] = num;
                if (num != 0) {
                    arr1.get(i).add(num);
                    arr2.get(j).add(num);
                    int k = getIndex(i, j);
                    arr3.get(k).add(num);
                }
            }
        }
        dfs(0, 0);
        if (finished) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    System.out.print(grid[i][j]);
                }
                System.out.println();
            }
        }
    }
    static void dfs(int x, int y) {
        if (x == 9) {
            finished = true;
            return;
        }

        int nx = x;
        int ny = y + 1;
        if (ny == 9) {
            nx = x + 1;
            ny = 0;
        }
        if (grid[x][y] == 0) {
            for (int n = 1; n <= 9; n++) {
                int k = getIndex(x, y);
                if (!arr1.get(x).contains(n) && !arr2.get(y).contains(n) && !arr3.get(k).contains(n)) {
                    grid[x][y] = n;
                    arr1.get(x).add(n);
                    arr2.get(y).add(n);
                    arr3.get(k).add(n);

                    dfs(nx, ny);

                    if (finished) {
                        return;
                    }

                    grid[x][y] = 0;
                    arr1.get(x).remove(n);
                    arr2.get(y).remove(n);
                    arr3.get(k).remove(n);
                }
            }
        } else {
            dfs(nx, ny);
        }
    }
    static int getIndex(int i, int j) {
        if (i < 3 && j < 3) return 0;
        else if (i < 3 && j < 6) return 1;
        else if (i < 3) return 2;
        else if (i < 6 && j < 3) return 3;
        else if (i < 6 && j < 6) return 4;
        else if (i < 6) return 5;
        else if (j < 3) return 6;
        else if (j < 6) return 7;
        else return 8;
    }
}