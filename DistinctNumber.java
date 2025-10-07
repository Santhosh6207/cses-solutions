import java.util.*;
import java.io.*;
public class DistinctNumber
{
   public static void main(String args[])throws IOException
{
  BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
  PrintWriter out=new PrintWriter(new BufferedOutputStream(System.out));
  int n=Integer.parseInt(br.readLine());
   HashSet<Integer>hs=new HashSet<>();
   String nums[]=br.readLine().split(" ");
    for(int i=0;i<n;i++)
   {
        hs.add(Integer.parseInt(nums[i]));
   }
  out.println(hs.size());
out.flush();
}
}