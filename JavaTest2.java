import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class JavaTest2{

    public static void main(String[] args)  throws IOException{

        BufferedReader r = new BufferedReader(
            new InputStreamReader(System.in));

        int number = Integer.parseInt(r.readLine());
        Map<String, Integer> nameAndCount = new HashMap<>();
        for(int i = 0; i < number; i++){
            String name = r.readLine();
            int namealreadyinmap = 0;
            if(nameAndCount.containsKey(name)){
                namealreadyinmap = nameAndCount.get(name);
                nameAndCount.put(name, namealreadyinmap+1);
            } else {
                nameAndCount.put(name, 1);
            }
        }
        for(int i = 0; i < number - 1; i++){
            String name = r.readLine();
            int namealreadyinmap = nameAndCount.get(name);
            nameAndCount.put(name, namealreadyinmap-1);
        }

        String noFinishName = "";
        for (String key : nameAndCount.keySet()) {
            if(nameAndCount.get(key) > 0 ){
                noFinishName = key;

            } 
        }
        
        System.out.println( noFinishName);
        //scanner.close(); // Close the scanner when done



    }
    


}