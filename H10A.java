import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.function.*;
public class H10A {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        recurse(N);
    }

    public static void recurse(int n) {
        System.out.print(n + " ");
        if (n != 1) {
            if (n % 2 == 0){
                recurse(n / 2);
            }  else {
            recurse(3 * n + 1);
            }
        }
        return;

    }
}

 

