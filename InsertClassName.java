import java.util.*;
import java.io.*;
public class InsertClassName{
static int N;

static boolean[][] adjMatrix = new boolean [500][500];
static boolean[][] visited = new boolean[500][500];
public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    N = Integer.parseInt(br.readLine ());
    for (int i = 0; i < N; i++) {
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int j = 0; j < N; j++){
        adjMatrix[i][j] = st.nextToken().equals("1");
        }
           
    }
    Deque<Integer> rDQ = new LinkedList<> ();
    Deque<Integer> cDQ = new LinkedList<> ();
    visited[0][0] = true;
    rDQ.addLast (0);
    cDQ.addLast (0);
    while (!rDQ.isEmpty()) {
        int r = rDQ.pollLast();
        int c = cDQ.pollLast();
        if (r - 1 >= 0 && !visited[r - 1][c] && !adjMatrix[r - 1][c]) {
            rDQ.addLast (r - 1);
            cDQ.addLast (c) ;
            visited[r - 1][c] = true;
    }
    if (c - 1 >= 0 && !visited[r][c - 1] && !adjMatrix[r][c - 1]) {
        rDQ.addLast (r);
        cDQ.addLast (c - 1);
        visited[r][c - 1] = true;
    }
    if (r + 1 <= N - 1 && !visited[r + 1][c] && !adjMatrix[r + 1][c]) {
        rDQ.addLast (r + 1);
        cDQ.addLast (c);
        visited[r + 1][c] = true;
    }
    if (c + 1 <= N- 1 && !visited[r][c + 1]&& !adjMatrix[r][c + 1]) {
        rDQ.addLast (r);
        cDQ.addLast (c + 1);
        visited[r][c + 1] = true;
    }
    if (visited[N - 1][N - 1])
        break;

    }
    if (visited[N - 1][N - 1]){
        System.out.println("yes");
    } else{
        System.out.println("no");
    }
}
}



