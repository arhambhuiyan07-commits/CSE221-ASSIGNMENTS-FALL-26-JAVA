import java.util.*;
import java.io.*;

public class a3 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int x1 = Integer.parseInt(st.nextToken())-1;
        int y1 = Integer.parseInt(st.nextToken())-1;
        int x2 = Integer.parseInt(st.nextToken())-1;
        int y2 = Integer.parseInt(st.nextToken())-1;

        int[][] v = new int[n][n];
        int[][] d = new int[n][n];

        int[] row = {-2,-2,-1,-1,1,1,2,2};
        int[] col = {-1,1,-2,2,-2,2,-1,1};

        Queue<Integer> q = new ArrayDeque<>();
        v[x1][y1] = 1;
        d[x1][y1] = 0;
        q.offer(x1);
        q.offer(y1);

        while(!q.isEmpty()){
            int old_row = q.poll();
            int old_col = q.poll();

            for(int i=0;i<8;i++){
                int r = old_row + row[i];
                int c = old_col + col[i];
                if(r>=0 && r<n && c>=0 && c<n && v[r][c] == 0){
                    v[r][c] = 1;
                    d[r][c] = d[old_row][old_col]+1;
                    q.offer(r);
                    q.offer(c);
                }
            }
        }

        if(v[x2][y2] == 0){
            pw.println(-1);
        }
        else{
            pw.println(d[x2][y2]);
        }

        pw.flush();
    }
}