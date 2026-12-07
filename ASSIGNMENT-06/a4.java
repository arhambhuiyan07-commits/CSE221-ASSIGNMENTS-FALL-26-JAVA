import java.util.*;
import java.io.*;

public class a4 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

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

        int[] d1 = bfs(arr,1,n);
        int farthest1 = 1;
        for(int i=1;i<=n;i++){
            if(d1[i]>d1[farthest1]){
                farthest1 = i;
            }
        }

        int[] d2 = bfs(arr,farthest1,n);
        int farthest2 = farthest1;
        for(int i=1;i<=n;i++){
            if(d2[i]>d2[farthest2]){
                farthest2 = i;
            }
        }

        pw.println(d2[farthest2]);
        pw.println(farthest1+" "+farthest2);
        pw.flush();
    }

    public static int[] bfs(ArrayList<ArrayList<Integer>> arr, int s, int n){
        Queue<Integer> q = new ArrayDeque<>();
        int[] v = new int[n+1];
        int[] d = new int[n+1];

        v[s] = 1;
        q.offer(s);

        while(!q.isEmpty()){
            int vtx = q.poll();
            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                if(v[adj] == 0){
                    v[adj] = 1;
                    d[adj] = d[vtx]+1;
                    q.offer(adj);
                }
            }
        }

        return d;
    }
}