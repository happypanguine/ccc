import java.io.*;

public class CCC2021J4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String x = br.readLine().trim();

        int l = 0, m = 0;

        // Count L and M
        for (int i = 0; i < x.length(); i++) {
            char c = x.charAt(i);
            if (c == 'L') l++;
            else if (c == 'M') m++;
        }

        //System.out.println("l " + l + " m " + m);

        int mcount = 0;
        int tot = 0;

        // First segment [0, l)
        for (int i = 0; i < l; i++) {
            char c = x.charAt(i);
            if (c != 'L') {
                tot++;
                if (c == 'M') {
                    mcount++;
                }
            }
        }
        //System.out.println(tot);
        //System.out.println(mcount);
        
        // Second segment [l, l + m)
        //if (x.charAt(i) == 'S' || (x.charAt(i) == 'L' && mc-- == 0))
        for (int i = l; i < l + m; i++) {
            char cur = x.charAt(i);
            if (cur == 'S') {
                tot++;
            } else if (cur == 'L' && mcount > 0) {
                mcount--;
            } else if(cur == 'L' && mcount == 0){
                tot++;
            }
        
        }

        System.out.println(tot);
    }
}
