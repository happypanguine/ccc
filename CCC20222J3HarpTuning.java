import java.util.*;
import java.io.*;

public class CCC20222J3HarpTuning {

     public static void main(String[] args) throws Exception {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //String s = br.readLine().trim();
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();

        int i = 0;
        while (i < s.length()) {

            // 1. Read string name (letters)
            int start = i;
            while (i < s.length() && 
                   Character.isLetter(s.charAt(i))) {
                i++;
            }
            String name = s.substring(start, i);

            // 2. Read sign
            char sign = s.charAt(i);
            i++;

            // 3. Read number
            start = i;
            while (i < s.length() 
                   && Character.isDigit(s.charAt(i))) {
                i++;
            } 
            int value = Integer.parseInt(s.substring(start, i));

            // 4. Output
            if (sign == '+') {
                System.out.println(name + " tighten " + value);
            } else {
                System.out.println(name + " loosen " + value);
            }
        }
    }
        

}