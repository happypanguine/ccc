

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.StringTokenizer;

public class GTLE16Contest {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    //static StringTokenizer st1, st2;

    public static void main(String[] args) throws IOException {
        int T = Integer.parseInt(br.readLine());
        Map<String, Integer> map = new HashMap<>();
        Map<Integer, String> mapOrder = new HashMap<>();
        for(int i = 1; i <= T ; i++){
            String s = br.readLine();
            map.put(s, i);
            mapOrder.put(i, s);
        }
        int N = Integer.parseInt(br.readLine());
        Map<String, List<Integer>> maptwo = new HashMap<>();
        for(int i = 1; i <= N; i++){
            String s = br.readLine();
            if(maptwo.containsKey(s)){
                List<Integer> list = maptwo.get(s);
                list.add(i);
                maptwo.put(s, list);
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                maptwo.put(s, list);
            }
        
        }
        for(int i = 1; i <= T ; i++){
            String word = mapOrder.get(i);
            List<Integer> wordIndex = maptwo.get(word);
            
            for(Integer str : wordIndex){
                System.out.println(str);
            }
        
        }

    } 
}