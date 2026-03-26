import java.io.*;
import java.util.*;

public class CCC2024J3{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        int Gold = -1;
        int Silver = -1;
        int Bronze = -1;
        HashMap<Integer, Integer> ScoreMap = new HashMap<>(); 
        for(int i = 0; i < N; i++){
            int Current = in.nextInt();
            if(ScoreMap.containsKey(Current)){
                int Count = ScoreMap.get(Current);
                ScoreMap.put(Current, Count + 1);
            } else {
                ScoreMap.put(Current, 1);
            }
            if(Current > Gold){
                Bronze = Silver;
                Silver = Gold;
                Gold = Current;
            } else if(Gold > Current && Current > Silver){
                Bronze = Silver;
                Silver = Current;
            } else if(Silver > Current && Current > Bronze){
                Bronze = Current;
            } 
            //System.out.println(Current + " " + Gold + " " + Silver + " " + Bronze);
            //The comment above is a debug method
        }
         System.out.println(Bronze + " " + ScoreMap.get(Bronze)); 
    }
}