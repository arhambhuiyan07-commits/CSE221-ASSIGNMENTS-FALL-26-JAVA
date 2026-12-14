import java.util.*;
import java.io.*;

public class a1 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int source = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());

        int[] from = new int[m];
        int[] to = new int[m];
        int[] w = new int[m];

        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        StringTokenizer st3 = new StringTokenizer(br.readLine());

        for(int i=0;i<m;i++){
            from[i] = Integer.parseInt(st1.nextToken());
            to[i] = Integer.parseInt(st2.nextToken());
            w[i] = Integer.parseInt(st3.nextToken());
        }

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        ArrayList<ArrayList<Integer>> wt = new ArrayList<>();

        for(int i=0;i<=n;i++){
            arr.add(new ArrayList<>());
            wt.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            arr.get(from[i]).add(to[i]);
            wt.get(from[i]).add(w[i]);
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>((x,y) -> Long.compare(x[0],y[0]));
        
        int[] v = new int[n+1];
        int[] p = new int[n+1];
        long[] d = new long[n+1];
        Arrays.fill(p, -1);
        Arrays.fill(d, Long.MAX_VALUE);

        p[source] = -1;
        d[source] = 0;
        pq.offer(new long[]{d[source],source});

        while(!pq.isEmpty()){
            long[] temp = pq.poll();
            int vtx = (int) temp[1];

            if(v[vtx] == 1){
                continue;
            }

            v[vtx] = 1;
            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                int wet = wt.get(vtx).get(i);

                if(d[adj] > d[vtx]+wet){
                    d[adj] = d[vtx]+wet;
                    p[adj] = vtx;
                    pq.offer(new long[]{d[adj],adj});
                }
            }
        }

        if(d[dest] == Long.MAX_VALUE){
            pw.println(-1);
        }
        else{
            pw.println(d[dest]);

            int[] path = new int[n];
            int idx = 0;
            int curr = dest;

            while(curr != -1){
                path[idx++] = curr;
                curr = p[curr];
            }

            for(int i= idx-1;i>=0;i--){
                if(i == 0){
                    pw.println(path[i]);
                }
                else{
                    pw.print(path[i]+" ");
                }
            }
        }

        pw.flush();
    }
}
