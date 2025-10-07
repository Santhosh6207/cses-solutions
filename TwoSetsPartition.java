import java.io.*;
import java.util.*;

public class TwoSetsPartition {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        int n = Integer.parseInt(br.readLine());
        long totalSum = (long) n * (n + 1) / 2;

        // If the total sum is odd, not possible
        if (totalSum % 2 != 0) {
            out.println("NO");
            out.flush();
            return;
        }

        List<Integer> set1 = new ArrayList<>();
        List<Integer> set2 = new ArrayList<>();
        long half = totalSum / 2;
        for (int i = n; i >= 1; i--) {
            if (half - i >= 0) {
                set1.add(i);
                half -= i;
            } else {
                set2.add(i);
            }
        }

        out.println("YES");
        out.println(set1.size());
        for (int x : set1) out.print(x + " ");
        out.println();
        out.println(set2.size());
        for (int x : set2) out.print(x + " ");
        out.println();

        out.flush();
    }
}
