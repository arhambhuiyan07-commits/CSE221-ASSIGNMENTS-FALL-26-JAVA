import java.util.*;
import java.io.*;

public class a8 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int s = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(br.readLine());

        int[] visited = new int[10000];
        int[] dist = new int[10000];

        for(int i=0;i<n;i++){
            int f = Integer.parseInt(br.readLine());
            visited[f] = 1;
        }

        if(visited[c] == 1){
            pw.println(-1);
            pw.flush();
            return;
        }

        Queue<Integer> q = new ArrayDeque<>();
        visited[s] = 1;
        dist[s] = 0;
        q.offer(s);

        while(!q.isEmpty()){
            int cur = q.poll();
            for(int pos=0;pos<4;pos++){
                int up = turn(cur,pos,1);
                int down = turn(cur,pos,-1);

                if(visited[up] == 0){
                    visited[up] = 1;
                    dist[up] = dist[cur]+1;
                    q.offer(up);
                }
                if(visited[down] == 0){
                    visited[down] = 1;
                    dist[down] = dist[cur]+1;
                    q.offer(down);
                }
            }
        }

        if(visited[c] == 1){
            pw.println(dist[c]);
        }
        else{
            pw.println(-1);
        }

        pw.flush();
    }

    // turns the wheel at position pos (0 = leftmost) by +1 or -1, wrapping 9 -> 0 and 0 -> 9
    public static int turn(int cur, int pos, int dir){
        int[] d = new int[4];
        d[0] = cur/1000;
        d[1] = (cur/100)%10;
        d[2] = (cur/10)%10;
        d[3] = cur%10;

        if(dir == 1){
            if(d[pos] == 9){
                d[pos] = 0;
            }
            else{
                d[pos]++;
            }
        }
        else{
            if(d[pos] == 0){
                d[pos] = 9;
            }
            else{
                d[pos]--;
            }
        }

        return d[0]*1000 + d[1]*100 + d[2]*10 + d[3];
    }
}