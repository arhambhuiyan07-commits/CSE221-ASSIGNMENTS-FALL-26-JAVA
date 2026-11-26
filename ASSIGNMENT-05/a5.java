import java.io.*;
import java.util.*;

public class a5 {
    static int[] visited;
    static int[] distance;
    static int[] res;
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<=n;i++){
            arr.add(new ArrayList<>());
        }

        for(int i=0;i<n-1;i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            arr.get(from).add(to);
            arr.get(to).add(from);
        }

        visited = new int[n+1];
        distance = new int[n+1];
        res = new int[n+1];

        Queue<Integer> q = new ArrayDeque<>();
        visited[r] = 1;
        distance[r] = 0;
        q.offer(r);

        while(!q.isEmpty()){
            int vtx = q.poll();
            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                if(visited[adj] == 0){
                    visited[adj] = 1;
                    distance[adj] = distance[vtx]+1;
                    q.offer(adj);
                }
            }
        }

        st = new StringTokenizer(br.readLine());
        int qu = Integer.parseInt(st.nextToken());
        for(int i=0;i<qu;i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            pw.println(dfs(arr,x));
        }

        pw.flush();
    }

    public static int dfs(ArrayList<ArrayList<Integer>> arr, int x){
        if(res[x] == 0){
            int count = 1;
            for(int i=0;i<arr.get(x).size();i++){
                int adj = arr.get(x).get(i);
                if(distance[x]<distance[adj]){
                    count += dfs(arr,adj);
                }
            }

            res[x] = count;
            return count;
        }
        else{
            return res[x];
        }
    }
}
