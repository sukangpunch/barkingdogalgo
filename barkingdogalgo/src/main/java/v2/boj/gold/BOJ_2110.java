package v2.boj.gold;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_2110 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int[] houses = new int[n];
        for (int i = 0; i < n; i++) {
            houses[i] = Integer.parseInt(br.readLine().trim());
        }

        System.out.println(solution(houses, c));
        br.close();
    }

    // 예제: houses = {1, 2, 8, 4, 9}, c = 3 -> 3
    static int solution(int[] houses, int c) {
        // TODO: 45분 안에 직접 구현
        return 0;
    }
}
