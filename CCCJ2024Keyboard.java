import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;

public class CCCJ2024Keyboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String og = sc.nextLine();
        String after = sc.nextLine();
        char quiet = '-';
        ArrayList<Character> x = new ArrayList<>();
        String alpha = "abcdefghijklmnopqrstuvwxyz";
        char replaced = '?';
        // Find candidates
        for (int i = 0; i < alpha.length(); i++) {
            char c = alpha.charAt(i);
            if (og.indexOf(c) != -1 && after.indexOf(c) == -1) {
                x.add(c);
            } else if (after.indexOf(c) != -1 && og.indexOf(c) == -1) {
                replaced = c;
            }
        }
        char sil;
        if (og.length() > after.length()) {
            String test1 = after.replace(replaced, x.get(0));
            String test2 = og.replace(String.valueOf(x.get(1)), "");
            if (test1.equals(test2)) {
                quiet = x.get(1);
                sil = x.get(0);
            } else {
                quiet = x.get(0);
                sil = x.get(1);
            }
        } else {
            sil = x.get(0);
        }
        System.out.println(sil + " " + replaced);
        System.out.println(quiet);
    }
}