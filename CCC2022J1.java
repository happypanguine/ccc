import java.io.*;
import java.util.*;

public class CCC2022J1{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int R = in.nextInt();
        int S = in.nextInt();
        int K = (R*8+S*3)-28;
        System.out.println(K);
    }
}