import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BronzeCountCCCJ2024J3{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        Map<Integer, Integer> map = new HashMap<>();
        int first = 0;
        int second = 0;
        int third = 0;

        for(int i = 0; i < N; i++){
            //get the the score from the next line
            int currentScore = in.nextInt();
            //find how many this score already in the map
            if(map.containsKey(currentScore)){
                int numbleOfparticipants =  map.get(currentScore);
                map.put(currentScore, numbleOfparticipants + 1);
            } else {
                map.put(currentScore, 1);
            }

            if(map.get(currentScore)== 1){

                if(currentScore > first){
                    third = second;
                    second = first;
                    first = currentScore;
                } else if (currentScore > second){
                    third = second;
                    second = currentScore;
                } else if( currentScore > third){
                    third = currentScore;
                }
            }
            
            //System.out.println(map);
            //System.out.println(first + " " + second + " " + third);
        }
        System.out.println(third + " " + map.get(third));
    }
}