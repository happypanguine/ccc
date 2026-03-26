import java.io.*;

public class CCC2021J5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int r = Integer.parseInt(br.readLine().trim());
        int c = Integer.parseInt(br.readLine().trim());
        int k = Integer.parseInt(br.readLine().trim());

        int[] kr = new int[r + 1];
        int[] kc = new int[c + 1];

        for (int i = 0; i < k; i++) {
            String[] parts = br.readLine().split(" ");
            char type = parts[0].charAt(0);
            int b = Integer.parseInt(parts[1]);

            if (type == 'R') {
                kr[b] ^= 1;   // toggle 0 ↔ 1
                System.out.println(kr[b]);
            } else {
                kc[b] ^= 1;
            }

        }

        long sr = 0, sc = 0;
        for (int i = 1; i <= r; i++) sr += kr[i];
        for (int i = 1; i <= c; i++) sc += kc[i];

        long ans = sr * c + sc * r - 2 * sr * sc;
        System.out.println(ans);
    }
}
