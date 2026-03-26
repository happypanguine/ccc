import java.util.Scanner;

public class TroublesomeKeysCCCJ4{

        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String keys = sc.nextLine();
        String screen = sc.nextLine();

        int i = 0, j = 0;

        Character sillyKey = null;
        Character wrongChar = null;
        Character quietKey = null;

        while (i < keys.length() && j < screen.length()) {
            char k = keys.charAt(i);
            char s = screen.charAt(j);

            if (k == s) {
                // Normal key
                i++;
                j++;
            } else {
                // Mismatch: either silly or quiet
                if (sillyKey == null || (k == sillyKey && s == wrongChar)) {
                    // Silly key
                    sillyKey = k;
                    wrongChar = s;
                    i++;
                    j++;
                } else {
                    // Quiet key
                    quietKey = k;
                    i++;
                }
            }
        }

        // Any remaining key presses must be quiet key presses
        while (i < keys.length()) {
            quietKey = keys.charAt(i);
            i++;
        }

        // Output
        System.out.println(sillyKey + " " + wrongChar);
        System.out.println(quietKey == null ? "-" : quietKey);
    }
     // public static void main(String[] args){
    //     Scanner in = new Scanner(System.in);
    //     String sillyKey = "-";
    //     String sillyKeyDisplay = "";
    //     String quietKey = "-";
    //     String tyString = in.next();
    //     String dString = in.next();
    //     //System.out.println(tyString);
    //     //System.out.println(dString);
    //     if(tyString.length()==dString.length()){
    //         for(int i = 0;  i < tyString.length(); i++){
    //             if(tyString.charAt(i) != dString.charAt(i)){
    //                 sillyKey = "" + tyString.charAt(i) ;
    //                 sillyKeyDisplay = "" + dString.charAt(i);
    //                 //System.out.println("1. : " + tyString.charAt(i) + " " + dString.charAt(i));
    //                 //System.out.println("2. : " + sillyKey + " " + sillyKeyDisplay);
    //                 break;
        
    //             }
    //             //System.out.println();
    //         }
    //         //System.out.println("11111111");


    //     } else{

    //     }
    //     System.out.println(sillyKey + " " + sillyKeyDisplay);
    //     System.out.println(quietKey);
    // }
}