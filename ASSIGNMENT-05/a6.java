import java.util.*;
import java.io.*;

public class a6 {
    static int[] visited;
    static int curr = 1;
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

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

        visited = new int[n+1];
        for(int i=1;i<=n;i++){
            if(visited[i] == 0){
                bfs(arr,i);
                curr++;
            }
        }

        for(int i=0;i<q;i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            if(visited[x] == visited[y]){
                pw.println("YES");
            }
            else{
                pw.println("NO");
            }
        }

        pw.flush();
    }

    public static void bfs(ArrayList<ArrayList<Integer>> arr, int s){
        Queue<Integer> q = new ArrayDeque<>();
        visited[s] = curr;
        q.offer(s);

        while(!q.isEmpty()){
            int vtx = q.poll();
            for(int j=0;j<arr.get(vtx).size();j++){
                int v = arr.get(vtx).get(j);
                if(visited[v] == 0){
                    visited[v] = curr;
                    q.offer(v);
                }
            }
        }
    }
}

