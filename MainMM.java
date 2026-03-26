import java.io.*;

public class MainMM {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int M = N / 2; // maximum survivors
        StringBuilder sb = new StringBuilder();

        // build repeating "_MM_" pattern until we reach N characters
        String pattern = "_MM_";
        while (sb.length() < N) sb.append(pattern);

        // trim to exactly N characters
        sb.setLength(N);

        System.out.println(M);
        System.out.println(sb.toString());
        System.out.println(13.0/40);
        System.out.println(17.0/52);
    }
}
