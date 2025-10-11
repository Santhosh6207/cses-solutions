import java.util.*;
import java.io.*;
public class TwoValues
{
  public static void main(String args[]) throws IOException
{
  BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  PrintWriter out = new PrintWriter(System.out);
   StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int x = Integer.parseInt(st.nextToken());
        
    int[] arr = new int[n];
     st = new StringTokenizer(br.readLine());
     for (int i = 0; i < n; i++) {
          arr[i] = Integer.parseInt(st.nextToken());
     }
     HashMap<Integer, Integer> map = new HashMap<>();
        boolean found = false;
        
        for (int i = 0; i < n; i++) {
            int need = x - arr[i];
            if (map.containsKey(need)) {
                out.println((map.get(need) + 1) + " " + (i + 1));
                found = true;
                break;
            }
            map.put(arr[i], i);
        }
        
        if (!found) {
            out.println("IMPOSSIBLE");
        }
        
        out.flush(); 
}
}