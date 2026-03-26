import java.util.Scanner;

public class CCC2020J4CyclicShifts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String T = sc.nextLine().trim();
        String S = sc.nextLine().trim();

        int lenT = T.length();
        int lenS = S.length();

        // Edge case: S is longer than T, no rotation can fit
        if (lenS > lenT) {
            System.out.println("no");
            return;
        }

        // All cyclic shifts of S appear as substrings of S+S
        String doubled = S + S;

        // Slide a window of size lenS over T
        // and check if that window exists in doubled
        for (int i = 0; i <= lenT - lenS; i++) {
            String window = T.substring(i, i + lenS);
            if (doubled.contains(window)) {
                System.out.println("yes");
                return;
            }
        }

        System.out.println("no");
    }
}

/*
```

---

### Example Walkthrough
```
T = "ABCDEABCD"
S = "CDEAB"

doubled = "CDEABCDEAB"

Window at i=2: "CDEAB" → found in doubled ✅ → output: yes
```
```
T = "HELLO"
S = "WORLD"

doubled = "WORLDWORLD"

  */

No window of size 5 from T found in doubled → output: no
