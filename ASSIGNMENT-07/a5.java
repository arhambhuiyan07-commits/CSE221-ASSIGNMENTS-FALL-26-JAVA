import java.util.*;
import java.io.*;

public class a5 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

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

        // d[node][parity of the last edge used]: 0 = even, 1 = odd
        long[][] d = new long[n+1][2];
        int[][] visited = new int[n+1][2];
        for(int i=0;i<=n;i++){
            Arrays.fill(d[i], Long.MAX_VALUE);
        }

        // each entry is {distance, node, parity}
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));

        // at the start any first edge is fine, so add both parities
        d[1][0] = 0;
        d[1][1] = 0;
        pq.offer(new long[]{0, 1, 0});
        pq.offer(new long[]{0, 1, 1});

        while(!pq.isEmpty()){
            long[] top = pq.poll();
            int vtx = (int)top[1];
            int par = (int)top[2];

            if(visited[vtx][par] == 1){
                continue;
            }
            visited[vtx][par] = 1;

            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                int wgt = wt.get(vtx).get(i);
                int p = wgt % 2;

                // two edges in a row with the same parity are not allowed
                if(p == par){
                    continue;
                }

                long nd = d[vtx][par] + wgt;
                if(d[adj][p] > nd){
                    d[adj][p] = nd;
                    pq.offer(new long[]{nd, adj, p});
                }
            }
        }

        long ans = Math.min(d[n][0], d[n][1]);

        if(ans == Long.MAX_VALUE){
            pw.println(-1);
        }
        else{
            pw.println(ans);
        }

        pw.flush();
    }
}