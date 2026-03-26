import java.io.*;

public class CCC2009J3 {

    // Function to adjust time on a 24-hour clock
    static int localTime(int t, int c) {
        int lt = t + c;

        // Adjust for previous or next day
        if (lt >= 2400) {
            lt -= 2400;
        } else if (lt < 0) {
            lt += 2400;
        }

        // Adjust for minute overflow
        if (lt % 100 >= 60) {
            lt = (lt / 100 * 100 + 100) + (lt % 100 - 60);
        }

        return lt;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int ottawaTime = Integer.parseInt(br.readLine().trim());

        System.out.println(localTime(ottawaTime, 0) + " in Ottawa");
        System.out.println(localTime(ottawaTime, -300) + " in Victoria");
        System.out.println(localTime(ottawaTime, -200) + " in Edmonton");
        System.out.println(localTime(ottawaTime, -100) + " in Winnipeg");
        System.out.println(localTime(ottawaTime, 0) + " in Toronto");
        System.out.println(localTime(ottawaTime, 100) + " in Halifax");
        System.out.println(localTime(ottawaTime, 130) + " in St. John's");
    }
}
