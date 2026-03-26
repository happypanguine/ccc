import java.util.*;
import java.io.*;
import java.rmi.server.SkeletonMismatchException;
    //class name
public class CCC2025J3ProductCodes {
//public static void main(String[] args){} | Main method
    //main method
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        for(int i=0; i<N; i++){
            String code = in.next();
            convertCode(code);
        }
    }
    public static void convertCode(String code){
        int codeLength = code.length();
        StringBuilder capitalizedletter = new StringBuilder();
        int total = 0;
            for(int j=0; j<codeLength; j++){
                char ch = code.charAt(j);

                if(Character.isUpperCase(ch)){
                    capitalizedletter.append(ch);
                } else if(Character.isDigit(ch) || ch == '-'){
                    int sign = 1;
                    if(ch == '-'){
                        sign = -1;
                        j++;
                    }
                    int number = 0;
                    while (j < codeLength && Character.isDigit(code.charAt(j))) {
                        number = number * 10 + (code.charAt(j)-'0');
                        j++;
                    }
                    total = total + (sign*number);
                    j--;
                    
                } 
            } 
            System.out.println(capitalizedletter.toString() + total);
    }
}
