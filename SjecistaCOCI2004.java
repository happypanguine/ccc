import java.io.*;
import java.util.HashMap;
import java.util.StringTokenizer;

public class SjecistaCOCI2004 {

public static void main(String[] args){
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
       try {
            String pairStr = in.readLine();
            int num = Integer.parseInt(pairStr);
            r = (num*(num-1)*(num-2)*(num-3))/(4*3*2*1);
            }
		catch(Exception e) {
			e.printStackTrace();
		}
        System.out.println(r);
    }
}