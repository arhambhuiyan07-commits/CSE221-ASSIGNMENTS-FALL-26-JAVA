import java.util.*;
import java.io.*;

public class a2 {
    static boolean[] visited;
    static int[] res;
    static int idx;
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

        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for(int i=0;i<m;i++){
            int from = Integer.parseInt(st1.nextToken());
            int to = Integer.parseInt(st2.nextToken());

            arr.get(from).add(to);
            arr.get(to).add(from);
        }

        visited = new boolean[n+1];
        res = new int[n];
        dfs(arr,1);
        for(int i=0;i<idx;i++){
            if(i == idx-1){
                pw.print(res[i]);
            }
            else{
                pw.print(res[i]+" ");
            }
        }
        pw.flush();
    }

    public static void dfs(ArrayList<ArrayList<Integer>> arr, int s){
        visited[s] = true;
        res[idx++] = s;
        for(int i=0;i<arr.get(s).size();i++){
            int vtx = arr.get(s).get(i);
            if(!visited[vtx]){
                dfs(arr,vtx);
            }
        }
    }
}
