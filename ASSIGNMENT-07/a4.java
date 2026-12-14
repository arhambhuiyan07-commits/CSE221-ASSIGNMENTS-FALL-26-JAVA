import java.util.*;
import java.io.*;

public class a4 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());

        long[] node_Weight = new long[n+1];
        st = new StringTokenizer(br.readLine());
        for(int i=1;i<=n;i++){
            node_Weight[i] = Long.parseLong(st.nextToken());
        }

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<=n;i++){
            arr.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            arr.get(from).add(to);
        }

        long[] d = new long[n+1];
        int[] visited = new int[n+1];
        Arrays.fill(d, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));

        d[s] = node_Weight[s];
        pq.offer(new long[]{d[s], s});

        while(!pq.isEmpty()){
            long[] top = pq.poll();
            int vtx = (int)top[1];

            if(visited[vtx] == 1){
                continue;
            }
            visited[vtx] = 1;

            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);

                long nd = d[vtx] + node_Weight[adj];
                if(d[adj] > nd){
                    d[adj] = nd;
                    pq.offer(new long[]{d[adj], adj});
                }
            }
        }

        if(d[dest] == Long.MAX_VALUE){
            pw.println(-1);
        }
        else{
            pw.println(d[dest]);
        }

        pw.flush();
    }
}