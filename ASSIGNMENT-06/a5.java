import java.util.*;
import java.io.*;

public class a5 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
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

        int[] v = new int[n+1];
        int[] d = new int[n+1];

        Queue<Integer> qu = new ArrayDeque<>();
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<s;i++){
            int source = Integer.parseInt(st.nextToken());
            if(v[source] == 0){
                v[source] = 1;
                d[source] = 0;
                qu.offer(source);
            }
        }

        while(!qu.isEmpty()){
            int vtx = qu.poll();
            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                if(v[adj] == 0){
                    v[adj] = 1;
                    d[adj] = d[vtx]+1;
                    qu.offer(adj);
                }
            }
        }

        st = new StringTokenizer(br.readLine());
        for(int i=0;i<q;i++){
            int dest = Integer.parseInt(st.nextToken());
            if(v[dest] == 1){
                pw.print(d[dest]);
            }
            else{
                pw.print(-1);
            }

            if(i != q-1){
                pw.print(" ");
            }
        }
        pw.println();
        pw.flush();
    }
}