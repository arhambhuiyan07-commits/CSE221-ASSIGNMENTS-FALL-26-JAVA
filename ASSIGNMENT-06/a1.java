import java.util.*;
import java.io.*;

public class a1 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int T = Integer.parseInt(br.readLine());
        for(int a=0;a<T;a++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
            for(int i=0;i<=n;i++){
                arr.add(new ArrayList<>());
            }

            int[] inDegree = new int[n+1];

            for(int i=0;i<m;i++){
                st = new StringTokenizer(br.readLine());
                int a1 = Integer.parseInt(st.nextToken());
                int b1 = Integer.parseInt(st.nextToken());

                arr.get(a1).add(b1);
                inDegree[b1]++;
            }

            Queue<Integer> q = new ArrayDeque<>();
            for(int i=1;i<=n;i++){
                if(inDegree[i] == 0){
                    q.offer(i);
                }
            }

            int[] order = new int[n];
            int idx = 0;
            while(!q.isEmpty()){
                int vtx = q.poll();
                order[idx++] = vtx;
                for(int i=0;i<arr.get(vtx).size();i++){
                    int adj = arr.get(vtx).get(i);
                    inDegree[adj]--;
                    if(inDegree[adj] == 0){
                        q.offer(adj);
                    }
                }
            }

            if(idx != n){
                pw.println(-1);
            }
            else{
                for(int i=0;i<n;i++){
                    if(i == n-1){
                        pw.println(order[i]);
                    }
                    else{
                        pw.print(order[i]+" ");
                    }
                }
            }
        }

        pw.flush();
    }
}

