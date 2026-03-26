import java.util.Scanner;

public class DusaYobisCCCJ24_2{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        //get the first line which is a positive integer D representing Dusa’s starting size.
        int D = in.nextInt();

        //we can safely to get the second line is a positive integer representing Yobi's size
        //and guaranteed to eventually encounter a Yobi that causes it to run away. 
        int sizeYobi = in.nextInt();
        while(D > sizeYobi ){
            D = D + sizeYobi;
            sizeYobi = in.nextInt();
        }

        System.out.println(D);
    }
}







































































        // for(int sizeYobi = in.nextInt(); dusaSize > sizeYobi; sizeYobi = in.nextInt()){
        //     dusaSize = dusaSize + sizeYobi;
        // }

        // boolean stillNeedToDo = true;
        // while(stillNeedToDo && D > sizeYobi ){
        //     D = D + sizeYobi;
        //     if(in.hasNextInt()){
        //         sizeYobi = in.nextInt();
        //     } else{
        //         stillNeedToDo = false;
        //     }
        // }