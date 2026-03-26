import java.util.ArrayList;
import java.util.Scanner;

public class Signage {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int w = scanner.nextInt();
        scanner.close();

        String[] words = {"WELCOME", "TO", "CCC", "GOOD", "LUCK", "TODAY"};
        ArrayList<String> currentLine = new ArrayList<>();
        int lineLength = 0;
        int wordIndex = 0;

        while (wordIndex < words.length) {
            String word = words[wordIndex];

            // Calculate length with the next word
            int potentialLength;
            if (currentLine.isEmpty()) {
                potentialLength = word.length();
            } else {
                potentialLength = lineLength + 1 + word.length();
            }

            // If the word fits, add it to the current line
            if (potentialLength <= w) {
                currentLine.add(word);
                lineLength = potentialLength;
                wordIndex++;
            } else {
                // Word doesn't fit, so format and print the current line
                printFormattedLine(currentLine, w);

                // Reset for a new line with the current word
                currentLine.clear();
                currentLine.add(word);
                lineLength = word.length();
                wordIndex++;
            }
        }

        // Print the last line
        if (!currentLine.isEmpty()) {
            printFormattedLine(currentLine, w);
        }
    }

    private static void printFormattedLine(ArrayList<String> words, int width) {
        StringBuilder lineBuilder = new StringBuilder();
        int numWords = words.size();

        if (numWords == 1) {
            lineBuilder.append(words.get(0));
            while (lineBuilder.length() < width) {
                lineBuilder.append('.');
            }
        } else {
            int totalWordLength = 0;
            for (String word : words) {
                totalWordLength += word.length();
            }

            int numGaps = numWords - 1;
            int totalPeriods = width - totalWordLength;

            int baseGap = totalPeriods / numGaps;
            int extraGaps = totalPeriods % numGaps;

            for (int i = 0; i < numWords; i++) {
                lineBuilder.append(words.get(i));
                if (i < numGaps) {
                    int gapSize = baseGap;
                    if (extraGaps > 0) {
                        gapSize++;
                        extraGaps--;
                    }
                    for (int j = 0; j < gapSize; j++) {
                        lineBuilder.append('.');
                    }
                }
            }
        }
        System.out.println(lineBuilder.toString());
    }
}