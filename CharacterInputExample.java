import java.util.Scanner;

public class CharacterInputExample {
    public static void main(String[] args) {
        // 1. Create a Scanner object for reading input from the keyboard
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        // 2. Prompt the user for input
        System.out.print("Enter a character: ");
        String str = scanner.next();

        // 3. Read the input as a String and get the first character
        // scanner.next() reads the next token (a word) as a String
        // .charAt(0) returns the character at the first index (index 0) of that String
        char ch = str.charAt(0);

        // 4. Print the character at the postion 0
        System.out.println("You entered: " + ch);
        System.out.println("N: " + N);
        boolean findnumber = false;
        for(int i = 0; i < N; i++){
            char c = str.charAt(i);
            if(c == '-'){
                System.out.println("found " + c);
            }

            System.out.println("You entered: at index " +  N + " is " + c);
        }

        // 5. Close the scanner to free up resources (good practice)
        scanner.close();
    }
}