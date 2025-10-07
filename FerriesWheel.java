import java.io.*;
import java.util.*;
  class FerriesWheel {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 
        // Read the number of elements and the maximum sum allowed (M)
        String[] firstLine = br.readLine().split(" ");
        int N = Integer.parseInt(firstLine[0]);
        int M = Integer.parseInt(firstLine[1]);
 
        // Read the array values
        String[] arvalues = br.readLine().split(" ");
        Integer ar[] = new Integer[N];
        for (int i = 0; i < N; i++) {
            ar[i] =Integer.parseInt(arvalues[i]);
        }
 
        // Sort the array
        Arrays.sort(ar);
        int low=0;
		int high=N-1;
		long ans=0;
		while(low<=high)
		{
		   if(ar[low]+ar[high]<=M)
		   {
			  ans++;
              low++;
               high--;			  
		   }			   
			else
			{
				ans++;
				high--;
			}
			
		}
 
        // Output the result
        System.out.println(ans);
    }
}
