import java.util.*;
import java.io.*;

public class a3 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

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

        long[] d = new long[n+1];
        int[] visited = new int[n+1];
        Arrays.fill(d, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));

        d[1] = 0;
        pq.offer(new long[]{0, 1});

        while(!pq.isEmpty()){
            long[] temp = pq.poll();
            int vtx = (int)temp[1];

            if(visited[vtx] == 1){
                continue;
            }
            visited[vtx] = 1;

            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                long w = wt.get(vtx).get(i);

                long nd = Math.max(d[vtx], w);  //HOW BAD THE PATH IS?
                if(d[adj] > nd){  //IS THE "BAD" PATH BETTER THAN CURREVT d[adj]?
                    d[adj] = nd;
                    pq.offer(new long[]{d[adj], adj});
                }
            }
        }

        for(int i=1;i<=n;i++){
            if(d[i] == Long.MAX_VALUE){
                pw.print(-1);
            }
            else{
                pw.print(d[i]);
            }

            if(i != n){
                pw.print(" ");
            }
        }
        pw.println();

        pw.flush();
    }
}
