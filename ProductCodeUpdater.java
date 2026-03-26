import java.util.Scanner;

public class ProductCodeUpdater {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            String code = scanner.nextLine();
            System.out.println(convertCode(code));
        }

        scanner.close();
    }

    private static String convertCode(String code) {
        StringBuilder uppercaseLetters = new StringBuilder();
        int sumNumber = 0;
        int codeLength = code.length();

        for (int i = 0; i < codeLength; i++) {
            char ch = code.charAt(i);

            // Collect uppercase letters
            if (Character.isUpperCase(ch)) {
                uppercaseLetters.append(ch);
            } else if (ch == '-' || Character.isDigit(ch)) {
            // Parse integers (positive or negative)
                int sign = 1;

                if (ch == '-') {
                    sign = -1;
                    i++; // move to digit after '-'
                }

                int number = 0;
                while(i < codeLength && Character.isDigit(code.charAt(i))){
                    number = number * 10 + (code.charAt(i) - '0');
                    i++;
                }

                sumNumber += sign * number;
                i--; // adjust because for-loop will increment i again
            }
            // lowercase letters are ignored automatically
        }

        return uppercaseLetters.toString() + sumNumber;
    }
}
