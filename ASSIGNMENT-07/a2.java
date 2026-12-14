import java.util.*;
import java.io.*;

public class a2 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());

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
            int weight = Integer.parseInt(st.nextToken());

            arr.get(from).add(to);
            wt.get(from).add(weight);
        }

        long[] ds = dijkstra(arr,wt,s,n);
        long[] dt = dijkstra(arr,wt,t,n);

        long best = Long.MAX_VALUE;
        int node = -1;

        for(int i=1;i<=n;i++){
            if(ds[i] != Long.MAX_VALUE && dt[i] != Long.MAX_VALUE){
                long time = Math.max(ds[i],dt[i]);
                if(time<best){
                    best = time;
                    node = i;
                }
            }
        }

        if(node == -1){
            pw.println(-1);
        }
        else{
            pw.println(best+" "+node);
        }

        pw.flush();
    }

    public static long[] dijkstra(ArrayList<ArrayList<Integer>> arr, ArrayList<ArrayList<Integer>> wt, int source, int n){
        PriorityQueue<long[]> pq = new PriorityQueue<>((x,y) -> Long.compare(x[0], y[0]));

        int[] v = new int[n+1];
        long[] d = new long[n+1];
        Arrays.fill(d, Long.MAX_VALUE);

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
                int w = wt.get(vtx).get(i);

                if(d[adj]>d[vtx]+w){
                    d[adj] = d[vtx]+w;
                    pq.offer(new long[]{d[adj],adj});
                }
            }
        }

        return d;
    }
}
