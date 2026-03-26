import java.util.Scanner;

public class SunshineRecord {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());
        char[] days = new char[n];

        // for (int i = 0; i < n; i++) {
        //     days[i] = scanner.nextLine().charAt(0);
        // }
        for (int i = 0; i < n; i++) {
            days[i] = scanner.nextLine().charAt(0);
        }

        scanner.close();

        int left = 0;
        int precipitationCount = 0;
        int maxSunshine = 0;

        for (int right = 0; right < n; right++) {
            if (days[right] == 'P') {
                precipitationCount++;
            }

            // Shrink window if more than one P
            while (precipitationCount > 1) {
                if (days[left] == 'P') {
                    precipitationCount--;
                }
                left++;
            }

            maxSunshine = Math.max(maxSunshine, right - left + 1);
        }

        System.out.println(maxSunshine);
    }
}
