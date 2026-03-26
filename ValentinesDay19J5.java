import java.io.*;
import java.util.HashMap;
import java.util.StringTokenizer;

public class ValentinesDay19J5 {

public static void main(String[] args) {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

		try {
            String pairStr = in.readLine();
            int num = Integer.parseInt(pairStr);
			
            HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();

            for(int i = 0 ; i < num; i++){
                String []tokens = in.readLine().split(" ");
                int n = Integer.parseInt(tokens[0]);
                int m = Integer.parseInt(tokens[1]);
                if(map.containsKey(n)){
                    int thecountingforthisslop = map.get(n);
                    map.put(n, thecountingforthisslop+1);

                } else{
                    map.put(n, 1);
                }
            }
            
            int total = 0;
            //int mapsize = map.keySet().size();
            for(int key : map.keySet()){
              total = total + map.get(key)* (num - map.get(key));
            }

			System.out.println(total/2);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}