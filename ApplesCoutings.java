import java.io.*;
import java.util.*;
public class ApplesCoutings{
//f(currentIndex, currentSum,) = min(f(currentIndex-1, previousSum+p_i), f(currentIndex-1,previousSum))
//if(currentIndex == n)
//return abs(2*currentSum-total)
static int numOfApples;
static long total;
static int[] apples;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        numOfApples = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        apples = new int[numOfApples];
        for (int i = 0 ;i < numOfApples; i++) {
            apples[i] = Integer.parseInt(st.nextToken());
            total += apples[i];
        }
        System.out.println(recurse(0,0));
    }
    public static long recurse(int index, long previousSum){
        if (index == numOfApples)
            return Math.abs(2 * previousSum - total);
        return Math.min(recurse(index + 1, previousSum + apples[index]), recurse(index + 1, previousSum));

    }

}