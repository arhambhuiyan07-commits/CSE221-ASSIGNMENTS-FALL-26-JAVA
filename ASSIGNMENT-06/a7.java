import java.util.*;
import java.io.*;

public class a7 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        String start = st.nextToken();
        String target = st.nextToken();

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<26;i++){
            arr.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            String word = br.readLine();
            int a = word.charAt(0)-'A';
            int b = word.charAt(word.length()-1)-'A';
            arr.get(a).add(b);
        }

        if(start.equals(target)){
            pw.println("YES");
            pw.flush();
            return;
        }

        int s = start.charAt(start.length()-1)-'A';
        int d = target.charAt(0)-'A';


        int[] v = new int[26];
        Queue<Integer> q = new ArrayDeque<>();
        v[s] = 1;
        q.offer(s);

        while(!q.isEmpty()){
            int vtx = q.poll();
            for(int i=0;i<arr.get(vtx).size();i++){
                int adj = arr.get(vtx).get(i);
                if(v[adj] == 0){
                    v[adj] = 1;
                    q.offer(adj);
                }
            }
        }

        if(v[d] == 0){
            pw.println("NO");
        }
        else{
            pw.println("YES");
        }

        pw.flush();
    }
}
