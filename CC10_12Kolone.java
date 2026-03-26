import java.io.*;
import java.util.*;
import java.util.StringTokenizer;

public class CC10_12Kolone {

public static void main(String[] args){
    try {

    
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine ());
        int N1 = Integer.parseInt(st.nextToken());
        int N2 = Integer.parseInt(st.nextToken());
        char[] arr = br.readLine().toCharArray();
        ArrayList<Character> Ist = new ArrayList<>();
        for (int i = N1 - 1; i >= 0; i--)
                Ist.add (arr [i]);
        arr = br.readLine().toCharArray();
        int T = Integer.parseInt(br.readLine());
        int front = 0;
        for (int i = 0; i < N2; i++)
        if (Math.min(Ist.size () + i - T, Ist.size()) < front) {
        Ist.add (front, arr [i]); 
        front++;
        } else
        Ist. add (Math. min (Ist . size () + i - T, Ist.size()), arr[i]);
        System. out.println (Ist.toString().replace(", ", "").replace("[" ,"").replace("]" ,"")); 
    } catch (Exception e) {
        // TODO: handle exception
    }
    }
}