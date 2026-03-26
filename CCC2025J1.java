import java.util.*;

public class CCC2025J1 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        int C = in.nextInt();
        int P = in.nextInt();
        if(C*P>=N){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }

}
