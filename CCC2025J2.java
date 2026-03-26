import java.util.*;

public class CCC2025J2 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int D = in.nextInt();
        int E = in.nextInt();
        for(int i=0; i<E; i++){
            String Symbol = in.next();
            int Q = in.nextInt();
            if(Symbol.equalsIgnoreCase("-")){
                D = D-Q;
            } else {
                D = D+Q;
            }
        }
        System.out.println(D);
    }
}