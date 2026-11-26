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
        int d = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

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

        int[][] r1 = bfs(arr,s,n);
        int[] visited1 = r1[0];
        int[] parent1 = r1[1];
        int[] distance1 = r1[2];

        int[][] r2 = bfs(arr,k,n);
        int[] visited2 = r2[0];
        int[] parent2 = r2[1];
        int[] distance2 = r2[2];

        if(visited1[k] != 1 || visited2[d] != 1){
            pw.println(-1);
        }
        else{
            pw.println(distance1[k]+distance2[d]);
            int dest1 = k;
            int[] path1 = new int[distance1[k]+1];
            path1[0] = dest1;
            

            for(int i=1;i<path1.length;i++){
                path1[i] = parent1[dest1];
                dest1 = parent1[dest1];
            }

            int dest2 = d;
            int[] path2 = new int[distance2[d]+1];
            path2[0] = dest2;

            for(int i=1;i<path2.length;i++){
                path2[i] = parent2[dest2];
                dest2 = parent2[dest2];
            }

            for(int i=path1.length-1;i>0;i--){
                pw.print(path1[i]+" ");
            }

            for(int i=path2.length-1;i>=0;i--){
                if(i==0){
                    pw.print(path2[i]);
                }
                else{
                    pw.print(path2[i]+" ");
                }
            }
        }

        pw.flush();
    }

    public static int[][] bfs(ArrayList<ArrayList<Integer>> arr, int s, int n){
        int[] visited = new int[n+1];
        int[] parent = new int[n+1];
        int[] distance = new int[n+1];

        visited[s] = 1;
        parent[s] = -1;
        distance[s] = 0;

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);

        while(!q.isEmpty()){
            int vtx = q.poll();
            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                if(visited[adj] == 0){
                    visited[adj] = 1;
                    parent[adj] = vtx;
                    distance[adj] = distance[vtx]+1;
                    q.offer(adj);
                }
            }
        }

        return new int[][] {visited,parent,distance};
    }
}
