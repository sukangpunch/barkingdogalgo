package v2.boj.gold;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_14503 {

    static int [] dy = {-1, 0, 1, 0};
    static int [] dx = {0, 1, 0, -1};
    static int n;
    static int m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int[][] room = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                room[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        System.out.println(solution(room, r, c, d));
        br.close();
    }

    static int solution(int[][] room, int r, int c, int d) {

        int result = 0;

        while(true){
            if(room[r][c] == 0){
                room[r][c] = 2;
                result += 1;
            }

            int cnt = 0;
            boolean check = false;
            while(cnt < 4){
                d = (d + 4 - 1) % 4;
                int ny = r + dy[d];
                int nx = c + dx[d];

                if(ny >=0 && ny < n && nx >= 0 && nx < m && room[ny][nx] == 0){
                    r = ny;
                    c = nx;
                    check = true;
                    break;
                }

                cnt++;
            }

            if(!check){
                int b = (d + 2) % 4;

                int ny = r + dy[b];
                int nx = c + dx[b];

                if(ny < 0 || nx < 0 || ny >= n || nx >= m || room[ny][nx] == 1){
                    break;
                }

                r = ny;
                c = nx;
            }

        }

        return result;
    }
}