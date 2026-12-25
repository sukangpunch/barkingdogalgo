package v2.boj.silver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_14888 {

    static int max = Integer.MIN_VALUE;
    static int min = Integer.MAX_VALUE;
    static int [] numbers;
    static int [] operators;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        numbers = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(st.nextToken());
        }

        // 순서대로 덧셈, 뺄셈, 곱셈, 나눗셈 개수
        operators = new int[4];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 4; i++) {
            operators[i] = Integer.parseInt(st.nextToken());
        }

        int[] answer = solution();
        System.out.println(answer[0]);
        System.out.println(answer[1]);
        br.close();
    }

    static int[] solution() {

        dfs(0, numbers[0]);
        return new int[]{max, min};
    }

    static void dfs(int idx, int cur){
        if(idx == numbers.length-1){
            max = Math.max(max, cur);
            min = Math.min(min, cur);
            return;
        }

        for(int op = 0; op < 4; op++){
            if(operators[op] == 0) continue;
            operators[op]--;
            dfs(idx + 1, calc(cur, numbers[idx+1], op));
            operators[op]++;
        }
    }

    private static int calc(int cur, int number, int op) {
        switch (op) {
            case 0: return cur + number;
            case 1: return cur - number;
            case 2: return cur * number;
            case 3: return cur / number;
            default: return 0;
        }
    }
}
