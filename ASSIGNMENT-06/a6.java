import java.util.*;
import java.io.*;

public class a6 {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

        String[] words = new String[n];
        int[] used = new int[26];
        int total = 0;

        for(int i=0;i<n;i++){
            words[i] = br.readLine();
            for(int j=0;j<words[i].length();j++){
                int c = words[i].charAt(j)-'a';
                if(used[c] == 0){
                    used[c] = 1;
                    total++;
                }
            }
        }

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<26;i++){
            arr.add(new ArrayList<>());
        }
        int[] inDegree = new int[26];

        for(int i=0;i<(n-1);i++){
            String a = words[i];
            String b = words[i+1];

            if(a.length() > b.length() && a.startsWith(b)){
                pw.println(-1);
                pw.flush();
                return;
            }

            int l = Math.min(a.length(), b.length());
            for(int j=0;j<l;j++){
                if(a.charAt(j) != b.charAt(j)){
                    int x = a.charAt(j)-'a';
                    int y = b.charAt(j)-'a';
                    arr.get(x).add(y);
                    inDegree[y]++;
                    break;
                }
            }
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i=0;i<26;i++){
            if(used[i] == 1 && inDegree[i] == 0){
                pq.offer(i);
            }
        }

        String res = "";
        int count = 0;
        while(!pq.isEmpty()){
            int vtx = pq.poll();
            res += (char)('a'+vtx);
            count++;
            for(int j=0;j<arr.get(vtx).size();j++){
                int adj = arr.get(vtx).get(j);
                inDegree[adj]--;
                if(inDegree[adj] == 0){
                    pq.offer(adj);
                }
            }
        }

        if(count != total){
            pw.println(-1);
        }
        else{
            pw.println(res);
        }

        pw.flush();
    }
}
