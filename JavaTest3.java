import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class JavaTest3{

    public static void main(String[] args)  throws IOException{

        BufferedReader r = new BufferedReader(
            new InputStreamReader(System.in));

        // System.out.print("Enter your name: ");
        // String name = r.readLine();

        // System.out.print("Enter your age: ");
        // int age = Integer.parseInt(r.readLine());

        //Scanner scanner = new Scanner(System.in);
        //System.out.print("Enter an integer: ");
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
        //System.out.println(nameAndCount);
        for(int i = 0; i < number - 1; i++){
            String name = r.readLine();
            int namealreadyinmap = nameAndCount.get(name);
            nameAndCount.put(name, namealreadyinmap-1);
        }
        //System.out.println(nameAndCount);
        
        // nameAndCount.entrySet().forEach(null);
        // for(int i = 0; i < nameAndCount.size(); i++){
        //     if(nameAndCount.get)
        //     nameAndCount.put(name, namealreadyinmap+1);
        // }
        String noFinishName = "";
        for (String key : nameAndCount.keySet()) {
            if(nameAndCount.get(key) > 0 ){
                noFinishName = key;

            } 
        }
        
        //System.out.println( noFinishName);
        //scanner.close(); // Close the scanner when done

System.out.println( "2");

    }
    


}