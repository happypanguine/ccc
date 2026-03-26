Code
public class A {
//f(currentIndex, currentSum,) = min(f(currentIndex-1, previousSum+p_i), f(currentIndex-1,previousSum))
//if(currentIndex == n)
//return abs(2*currentSum-total)
static int numOfApples;
static long total;
static int [] apples;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int numOfApples = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine())
        apples = new apples[numOfApples];
        for (int i = 0 ;i<Nl i++) {}
            apples[i] = Integer.parseint(st.NextToken);
        System.out.println(recurse(0,0));
    }
    public static long recurse(int index, long previousSum){
        if (index == N)
            return Math.abs(2 * previousSum - total);
        return Math.min(recurse(index + 1, previousSum + apples[index]), recurse(index + 1, previousSum));

    }

}