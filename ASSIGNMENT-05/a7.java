import java.util.*;
import java.io.*;

public class a7 {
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

        int[] inDegree = new int[n+1];

        for(int i=0;i<m;i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            arr.get(from).add(to);
            inDegree[to]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i=1;i<=n;i++){
            if(inDegree[i] == 0){
                q.offer(i);
            }
        }

        int count = 0;
        while(!q.isEmpty()){
            int vtx = q.poll();
            count++;
            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                inDegree[adj]--;
                if(inDegree[adj] == 0){
                    q.offer(adj);
                }
            }
        }

        if(count == n){
            pw.println("NO");
        }
        else{
            pw.println("YES");
        }

        pw.flush();
    }
}