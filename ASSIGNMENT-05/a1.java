import java.util.*;
import java.io.*;

public class a1 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<=n;i++){
            arr.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            arr.get(from).add(to);
            arr.get(to).add(from);
        }

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n+1];
        visited[1] = true;
        q.offer(1);

        while(!q.isEmpty()){
            int vtx = q.poll();
            pw.print(vtx+" ");
            for(int j=0;j<arr.get(vtx).size();j++){
                int v = arr.get(vtx).get(j);
                if(!visited[v]){
                    visited[v] = true;
                    q.offer(v);
                }
            }
        }

        pw.flush();
    }
}
