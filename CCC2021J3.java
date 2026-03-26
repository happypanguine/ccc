import java.util.Scanner;

public class CCC2021J3{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String str = in.next();
        String prviewDirection = "";
        while(!str.equalsIgnoreCase("99999")){
            //System.out.println(str);
            int sum = (str.charAt(0) - '0') + (str.charAt(1)-'0');
            if(sum==0){
                System.out.println(prviewDirection + " " + str.substring(2));
            } else if( sum % 2 == 1) {
                System.out.println("left"  + " " +str.substring(2));
                prviewDirection = "left";
            } else {
                System.out.println("right"  + " " +str.substring(2));
                prviewDirection = "right";
            }
            //System.out.println(sum);
            str = in.next();

        }
    }
}