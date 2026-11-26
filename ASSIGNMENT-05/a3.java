import java.util.*;
import java.io.*;

public class a3 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int source = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<=n;i++){
            arr.add(new ArrayList<>());
        }

        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for(int i=0;i<m;i++){
            int from = Integer.parseInt(st1.nextToken());
            int to = Integer.parseInt(st2.nextToken());

            arr.get(from).add(to);
            arr.get(to).add(from);
        }

        for(int i=1;i<=n;i++){
            Collections.sort(arr.get(i));
        }

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n+1];
        int[] parent = new int[n+1];
        int[] dist = new int[n+1];
        visited[source] = true;
        parent[source] = -1;
        dist[source] = 0;
        q.offer(source);

        while(!q.isEmpty()){
            int vtx = q.poll();
            for(int j=0;j<arr.get(vtx).size();j++){
                int v = arr.get(vtx).get(j);
                if(!visited[v]){
                    visited[v] = true;
                    parent[v] = vtx;
                    dist[v] = dist[vtx]+1;
                    q.offer(v);
                }
            }
        }

        if(visited[dest]){
            pw.println(dist[dest]);
            int[] path = new int[dist[dest]+1];
            path[0] = dest;
            for(int i=1;i<path.length;i++){
                path[i] = parent[dest];
                dest = parent[dest];
            }

            for(int i=path.length-1;i>=0;i--){
                if(i == 0){
                    pw.print(path[i]);
                }
                else{
                    pw.print(path[i]+" ");
                }
            }
        }
        else{
            pw.println(-1);
        }

        pw.flush();
    }
}
