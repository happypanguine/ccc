import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.*;
import java.util.*;

public class CCC2022J4GoodGroups {
    public static void main(String[] args) throws Exception{
               BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int nX = Integer.parseInt(br.readLine().trim());
        String[][] x = new String[nX][2];
        for (int i = 0; i < nX; i++) {
            x[i] = br.readLine().split(" ");
        }

        int nY = Integer.parseInt(br.readLine().trim());
        String[][] y = new String[nY][2];
        for (int i = 0; i < nY; i++) {
            y[i] = br.readLine().split(" ");
        }

        int g = Integer.parseInt(br.readLine().trim());
        HashMap<String, Integer> groups = new HashMap<>();

        HashMap<String, List<String> >groupswithname = new HashMap<>();

        int cnt = 0;
        for (int i = 0; i < g; i++) {
            String[] parts = br.readLine().split(" ");
            // groups.put(parts[0], cnt);
            // groups.put(parts[1], cnt);
            // groups.put(parts[2], cnt);


            //HashMap<String, List<String>> groupswithname = new HashMap<>();

            List<String> list1 = new ArrayList<String>();
            list1.add(parts[1]);
            list1.add(parts[2]);
            groupswithname.put(parts[0], list1);

            List<String> list2 = new ArrayList<String>();
            list2.add(parts[0]);
            list2.add(parts[2]);
            groupswithname.put(parts[1], list2);
            
            List<String> list3 = new ArrayList<String>();
            list3.add(parts[0]);
            list3.add(parts[1]);
            groupswithname.put(parts[2], list3);


            // for (int j = 0; j < parts.length; j++) {
            //     List<String> others = new ArrayList<>();
            //     for (int k = 0; k < parts.length; k++) {
            //         if (j != k) {
            //             others.add(parts[j]);
            //         }
            //     }
            //     groupswithname.put(parts[j], others);
            // }
            
            cnt++;
        }

        int ans = 0;

        // Check x conditions
        for (String[] item : x) {
            // if (!groups.get(item[0]).equals(groups.get(item[1]))) {
            //     ans++;
            // }
            if (!groupswithname.get(item[0]).contains(item[1])) {
                ans++;
            }
        }

        // Check y conditions
        for (String[] item : y) {
            // if (groups.get(item[0]).equals(groups.get(item[1]))) {
            //     ans++;
            // }
            if (groupswithname.get(item[0]).contains(item[1])) {
                ans++;
            }
        }

        System.out.println(ans);
    }
}