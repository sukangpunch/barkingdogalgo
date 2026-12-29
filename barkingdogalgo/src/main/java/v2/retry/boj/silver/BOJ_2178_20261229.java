package v2.retry.boj.silver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ_2178_20261229 {

    static class Node{
        int y;
        int x;
        int cnt;

        public Node(int y, int x, int cnt){
            this.y = y;
            this.x = x;
            this.cnt = cnt;
        }
    }

    static int [] dy = {0, 1, -1, 0};
    static int [] dx = {1, 0, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int [][]map = new int[N][M];

        for(int i=0; i<N; i++){
            String line = br.readLine();
            for(int j=0; j<line.length(); j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }

        int result = solution(N, M, map);
        System.out.println(result);
        br.close();
    }

    static int solution(int N, int M, int [][] map) {
        Queue<Node> q = new LinkedList<>();
        q.add(new Node(0, 0, 1));

        map[0][0] = 0;
        while(!q.isEmpty()){
            Node now = q.poll();

            if(now.y == N-1 && now.x == M-1){
                return now.cnt;
            }

            for(int i=0; i<4; i++){
                int ny = now.y + dy[i];
                int nx = now.x + dx[i];

                if(ny>=0 && ny < N && nx >= 0 && nx < M && map[ny][nx] != 0){
                    map[ny][nx] = 0;
                    q.add(new Node(ny, nx, now.cnt+1));
                }
            }

        }

        return 0;
    }
}
