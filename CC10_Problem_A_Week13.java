public class Main {
import java.util.*;
import java.io.*;

public class Main {

    static int N;
    static int[][] grid;
    static boolean[][] visited;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine().trim());

        grid = new int[N][N];
        visited = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            for (int j = 0; j < N; j++) {
                grid[i][j] = Integer.parseInt(parts[j]);
            }
        }

       
        if (grid[0][0] == 1 || grid[N-1][N-1] == 1) {
            System.out.println("no");
            return;
        }

       
        boolean canReach = dfs(0, 0);

        System.out.println(canReach ? "yes" : "no");
    }
static boolean dfs(int r, int c) { 
        if (r < 0 || r >= N || c < 0 || c >= N) return false;
        if (grid[r][c] == 1 || visited[r][c]) return false; 
        if (r == N - 1 && c == N - 1) return true;
        visited[r][c] = true;

       
        if (dfs(r + 1, c)) return true;
        if (dfs(r - 1, c)) return true;
        if (dfs(r, c + 1)) return true;
        if (dfs(r, c - 1)) return true;

        return false;
    }
}


}