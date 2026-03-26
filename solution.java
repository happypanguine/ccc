import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class solution {
    public static void main(String[] args) throws IOException{ 
      BufferedReader br = new BufferedReader(new FileReader("whereami.in"));
      PrintWriter pw = new PrintWriter("whereami.out");
      int N = Integer.parseInt(br.readLine());
      String s = br.readLine();
      for (int size = 1; size <= N; size++) {
        Set<String> sset = new HashSet <>();
        boolean endSearch = true;
        for (int i = 0; i <= N - size; i++) {
          if (sset.contains(s.substring(i, i+size))) {
            endSearch = false;
            break;

          }
          sset.add(s.substring(i,i+size));
          
        }
        if (endSearch) {
          pw.println(size);
          pw.close();
          break;
        }
      }
}
}