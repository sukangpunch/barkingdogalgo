package v2.boj.silver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_14888 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        int[] numbers = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(st.nextToken());
        }

        int[] operators = new int[4];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 4; i++) {
            operators[i] = Integer.parseInt(st.nextToken());
        }

        int[] answer = solution(numbers, operators);
        System.out.println(answer[0]);
        System.out.println(answer[1]);
        br.close();
    }

    static int[] solution(int[] numbers, int[] operators) {
        // TODO: 45분 안에 구현한다. 정답 코드는 PR 뼈대에 넣지 않는다.
        // 반환값: {최댓값, 최솟값}
        return new int[]{0, 0};
    }
}
