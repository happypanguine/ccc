import java.io.*;
import java.util.*;

public class LatinLetters {

    public static void main(String[] args) throws IOException{
        //try{

        
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter out = new PrintWriter(System.out);
            int N = Integer.parseInt(br.readLine());
            Deque<Character> dq = new LinkedList<>();
            String s = br.readLine();
            for(char c : s.toCharArray()) {
                if (dq.isEmpty())
                    dq.addLast(c);
                else {
                    if(c <= dq.peekFirst())
                        dq.addFirst(c);
                    else{
                     dq.addLast(c); 
                    }
                }
            }
            while (!dq.isEmpty()) {
                System.out.print(dq.peekFirst());
                dq.removeFirst();
            }
            System.out.print("\n");
            out.flush();

            
    }

}
 
