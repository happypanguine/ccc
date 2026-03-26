import java.io.*;
import java.util.*;

public class Foo {

    static int N;
    static ArrayList<Integer>[] adjlist;
    static int[] visited = new int[10001];

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken()) + 1;
        adjlist = new ArrayList[N];
        for (int i = 1; i < N; i++) {
            adjlist[i] = new ArrayList<>();
            st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());
            for (int j = 0; j < M; j++) {
                int b = Integer.parseInt(st.nextToken());
                adjlist[i].add(b);
            }
        }

        for (int i = 1; i < N; i++)
            visited[i] = -1;
        Deque<Integer> deque = new LinkedList<>();
        visited[1] = 1;
        deque.addLast(1);
        while (!deque.isEmpty()) {
            int x = deque.pollFirst();
            for (int v : adjlist[x])
                if (visited[v] == -1) {
                    deque.addLast(v);
                    visited[v] = visited[x] + 1;
                }
        }
        String finishable = "Y\n";
        int fastest = 10000;
        for (int i = 1; i < N; i++) {
            if (visited[i] == -1)
                finishable = "N\n";
            if (adjlist[i].size() == 0 && visited[i] != -1)
                fastest = Math.min(fastest, visited[i]);

        }

        System.out.println(finishable + fastest);

    }

}

// coment
// comet

// winner