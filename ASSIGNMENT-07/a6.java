import java.util.*;
import java.io.*;

public class a6 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        ArrayList<ArrayList<Integer>> wt = new ArrayList<>();
        for(int i=0;i<=n;i++){
            arr.add(new ArrayList<>());
            wt.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            arr.get(from).add(to);
            wt.get(from).add(w);
            arr.get(to).add(from);
            wt.get(to).add(w);
        }

        long[] ds = dijkstra(arr, wt, n, s);
        long[] dd = dijkstra(arr, wt, n, dest);

        long shortest = ds[dest];
        if(shortest == Long.MAX_VALUE){
            pw.println(-1);
            pw.flush();
            return;
        }

        long best = Long.MAX_VALUE;
        for(int u=1;u<=n;u++){
            if(ds[u] == Long.MAX_VALUE){
                continue;
            }
            for(int i=0;i<arr.get(u).size();i++){
                int v = arr.get(u).get(i);
                long w = wt.get(u).get(i);

                if(dd[v] == Long.MAX_VALUE){
                    continue;
                }

                long total = ds[u] + w + dd[v];
                if(total > shortest && total < best){
                    best = total;
                }
            }
        }

        if(best == Long.MAX_VALUE){
            pw.println(-1);
        }
        else{
            pw.println(best);
        }

        pw.flush();
    }

    public static long[] dijkstra(ArrayList<ArrayList<Integer>> arr, ArrayList<ArrayList<Integer>> wt, int n, int s){
        long[] d = new long[n+1];
        int[] visited = new int[n+1];
        Arrays.fill(d, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));

        d[s] = 0;
        pq.offer(new long[]{0, s});

        while(!pq.isEmpty()){
            long[] top = pq.poll();
            int u = (int)top[1];

            if(visited[u] == 1){
                continue;
            }
            visited[u] = 1;

            for(int i=0;i<arr.get(u).size();i++){
                int v = arr.get(u).get(i);
                long w = wt.get(u).get(i);

                if(d[v] > d[u] + w){
                    d[v] = d[u] + w;
                    pq.offer(new long[]{d[v], v});
                }
            }
        }

        return d;
    }
}