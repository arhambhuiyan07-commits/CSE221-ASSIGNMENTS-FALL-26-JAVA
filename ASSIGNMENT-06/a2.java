import java.util.*;
import java.io.*;

public class a2 {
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

        int[] color = new int[n+1];
        int total = 0;

        for(int i=1;i<=n;i++){
            if(color[i] == 0){
                Queue<Integer> q = new ArrayDeque<>();
                int c1 = 0;
                int c2 = 0;

                color[i] = 1;
                c1++;

                q.offer(i);

                while(!q.isEmpty()){
                    int vtx = q.poll();
                    for(int j=0;j<arr.get(vtx).size();j++){
                        int adj = arr.get(vtx).get(j);
                        if(color[adj] == 0){
                            if(color[vtx] == 1){
                                color[adj] = 2;
                                c2++;
                            }
                            else{
                                color[adj] = 1;
                                c1++;
                            }

                            q.offer(adj);
                        }
                    }
                }

                total += Math.max(c1, c2);
            }
        }

        pw.println(total);
        pw.flush();
    }
}