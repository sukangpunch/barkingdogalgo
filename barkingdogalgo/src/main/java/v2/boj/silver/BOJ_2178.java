package v2.boj.silver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class BOJ_2178 {

    static class Node {
        int y;
        int x;
        int cnt;

        public Node(int y, int x, int cnt){
            this.y = y;
            this.x = x;
            this.cnt = cnt + 1;
        }
    }

    static int [] dy = {1,-1,0,0};
    static int [] dx = {0, 0, 1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String [] input = br.readLine().split(" ");
        int N = Integer.parseInt(input[0]);
        int M = Integer.parseInt(input[1]);

        int [][] map = new int[N][M];

        for(int i=0; i<N; i++){
            String line = br.readLine();
            for(int j=0; j<M; j++){
                map[i][j] = Integer.parseInt(String.valueOf(line.charAt(j)));
            }
        }

        int result = solution(map, N, M);

        System.out.println(result);
        br.close();
    }

    static int solution(int [][]map, int N, int M) {
        Node start = new Node(0,0,0);
        Deque<Node> q = new ArrayDeque<>();
        q.add(start);
        boolean [][] visited = new boolean[N][M];
        visited[0][0] = true;

        while(!q.isEmpty()){
            Node now = q.pop();
            if(now.y == N-1 && now.x == M-1){
                return now.cnt;
            }

            for(int i=0; i<4; i++){
                int ny = now.y + dy[i];
                int nx = now.x + dx[i];

                if(ny >=0 && ny < N && nx >=0 && nx < M && map[ny][nx] == 1 && !visited[ny][nx]){
                    visited[ny][nx] = true;
                    q.add(new Node(ny, nx, now.cnt));
                }
            }
        }

        return -1;
    }
}
