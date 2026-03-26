import java.util.Scanner;

public class SushiJCCC24_1{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        int R = in.nextInt();
        int G = in.nextInt();
        int B = in.nextInt();

        int total = R * 3 + G * 4 + B * 5;
        System.out.println(total);
    }
}