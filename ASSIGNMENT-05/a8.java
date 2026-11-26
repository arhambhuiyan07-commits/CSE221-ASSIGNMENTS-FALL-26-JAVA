import java.util.*;
import java.io.*;

public class a8 {
    static int[][] visited;
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());

        char[][] grid = new char[r][h];
        for(int i=0;i<r;i++){
           String s = br.readLine();
           for(int j=0;j<h;j++){
            grid[i][j] = s.charAt(j);
           } 
        }

        visited = new int[r][h];

        int max = 0;
        for(int i=0;i<r;i++){
            for(int j=0;j<h;j++){
                if(visited[i][j] == 0 && grid[i][j] != '#'){
                    int sum = bfs(grid,i,j);
                    if(sum>max){
                        max = sum;
                    }
                }
            }
        }

        pw.println(max);
        pw.flush();
    }

    public static int bfs(char[][] grid, int i, int j){
        Queue<Integer> q = new ArrayDeque<>();
        int count = 0;
        visited[i][j] = 1;
        q.offer(i);
        q.offer(j);

        if(grid[i][j] == 'D'){
            count++;
        }

        int[] r = {-1,0,0,1};
        int[] c = {0,-1,1,0};

        while(!q.isEmpty()){
            int row = q.poll();
            int col = q.poll();
            
            for(int t=0;t<4;t++){
                int new_row = row+r[t];
                int new_col = col+c[t];
                if(new_row >=0 && new_row<grid.length && new_col >= 0 && new_col<grid[0].length && grid[new_row][new_col] != '#' && visited[new_row][new_col]==0){
                    if(grid[new_row][new_col] == 'D'){
                        count++;
                    }
                    visited[new_row][new_col] = 1;
                    q.offer(new_row);
                    q.offer(new_col);
                }
            }
        }

        return count;
    }
}