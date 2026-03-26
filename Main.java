import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int M = N / 2;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < M; i++) {
            sb.append("M_");
        }
        if (N % 2 == 1) sb.append("_");  // if odd, add one more underscore

        // ensure correct length (in case of trimming)
        String pattern = sb.substring(0, N);

        System.out.println(M);
        System.out.println(pattern);
    }
}