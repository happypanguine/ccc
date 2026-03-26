import java.util.*;

public class CCC2022J2J2FergusonballRatings {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
    
        int count = 0;
        for(int i = 0; i < N; i++){
            int goal = in.nextInt();
            int foul = in.nextInt();
            int playerpoints  = goal * 5 - foul * 3 ;
            if(playerpoints > 40 ){
                count++;
            }
        }
        if(count==N){
            System.out.println(count+"+");
        } else {
            System.out.println(count);
        }
        


    }
    
}
