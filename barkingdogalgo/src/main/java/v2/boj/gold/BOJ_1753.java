package v2.boj.gold;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ_1753 {

    static class Edge{
        int v;
        int w;

        public Edge(int v, int w){
            this.v = v;
            this.w = w;
        }
    }

    static int INF = (20000 - 1) * 10 + 1;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(br.readLine().trim());

        int[][] edges = new int[e][3];
        for (int i = 0; i < e; i++) {
            st = new StringTokenizer(br.readLine());
            edges[i][0] = Integer.parseInt(st.nextToken());
            edges[i][1] = Integer.parseInt(st.nextToken());
            edges[i][2] = Integer.parseInt(st.nextToken());
        }

        System.out.print(solution(v, k, edges));
        br.close();
    }

    // 예제: v = 5, k = 1, edges = {{5,1,1},{1,2,2},{1,3,3},{2,3,4},{2,4,5},{3,4,6}}
    // -> "0\n2\n3\n7\nINF\n"
    static String solution(int v, int k, int[][] edges) {
        ArrayList<ArrayList<Edge>> ll = new ArrayList<>();
        for(int i=0; i<=v; i++){
            ll.add(new ArrayList<>());
        }

        for(int i=0; i<edges.length; i++){
            int start = edges[i][0];
            int end = edges[i][1];
            int w = edges[i][2];
            ll.get(start).add(new Edge(end, w));
        }

        int [] distance = new int[v+1];
        for(int i=1; i<=v; i++){
            distance[i] = INF;
        }
        distance[k] = 0;

        boolean [] visited = new boolean[v+1];

        PriorityQueue<Edge> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.w, b.w));
        pq.add(new Edge(k, 0));

        while(!pq.isEmpty()){
            Edge now = pq.poll();
            visited[now.v] = true;
            for(Edge next : ll.get(now.v)){
                if(distance[next.v] > distance[now.v] + next.w && !visited[next.v]){
                    distance[next.v] = distance[now.v] + next.w;
                    pq.add(new Edge(next.v, distance[next.v]));
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i=1; i<=v; i++){
            if(distance[i] == INF){
                sb.append("INF").append("\n");
            }else{
                sb.append(distance[i]).append("\n");
            }
        }

        return sb.toString();
    }
}
