import java.util.*;
import java.io.*;

public class a7 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int T = Integer.parseInt(br.readLine());
        for(int t=0;t<T;t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[] from = new int[m];
            int[] to = new int[m];
            long[] w = new long[m];

            for(int i=0;i<m;i++){
                st = new StringTokenizer(br.readLine());
                from[i] = Integer.parseInt(st.nextToken());
                to[i] = Integer.parseInt(st.nextToken());
                w[i] = Long.parseLong(st.nextToken());
            }

            long[] d = new long[n+1];
            Arrays.fill(d, Long.MAX_VALUE);
            d[1] = 0;

            for(int round=0;round<(n-1);round++){
                boolean changed = false;

                for(int i=0;i<m;i++){
                    if(d[from[i]] != Long.MAX_VALUE && d[from[i]] + w[i] < d[to[i]]){
                        d[to[i]] = d[from[i]] + w[i];
                        changed = true;
                    }
                }

                if(!changed){
                    break;
                }
            }

            pw.println(d[n]);
        }

        pw.flush();
    }
}
