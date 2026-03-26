import java.util.*;

public class CC10_8{//Needs to match the file name
//Anything after the double slash is a comment, and it doesn't extend to the next line.
    public static void main(String[] args){// main must exist
        System.out.println("hi"); //System.out is nessecary before some functions.
        //if we have ln we have a new line, but if we don't have ln it stays on the same line.
    Scanner in = new Scanner(System.in);
    System.out.println("please enter a number below");
    int a = in.nextInt();

    System.out.println("You entered the number : " + a);
    in.close();
    System.out.println(1.2-1.0);
    System.out.println(1.1-1.0);
    }  
}
