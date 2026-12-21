package v1.it_company_work_book.gold;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_7490 {

    static int count;
    static StringBuilder result;
    static char[] oper = {' ', '+', '-'};
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        for (int t = 0; t < N; t++) {
            int sequenceLength = arr[t];
            count = 0;
            result = new StringBuilder();
            backtrack(1, sequenceLength);
            sb.append("\n");
        }

        System.out.println(sb);
        br.close();
    }

    private static void backtrack(int now, int depth) {
        if (depth == now - 1) {
            int sum = sum(result);
            if (sum == 0) {
                sb.append(result).append("\n");
            }
        } else {
            result.append(now);
            if (now == depth) {
                backtrack(now + 1, depth);
            } else {
                for (int j = 0; j < oper.length; j++) {
                    result.append(oper[j]);
                    backtrack(now + 1, depth);
                    result.deleteCharAt(result.length() - 1);
                }
            }
            result.deleteCharAt(result.length() - 1);
        }
    }

    private static int sum(StringBuilder result) {
        String trim = result.toString().replace(" ", "");
        StringTokenizer tokenizer = new StringTokenizer(trim, "+-", true);
        int sum = Integer.parseInt(tokenizer.nextToken());

        while (tokenizer.hasMoreTokens()) {
            String op = tokenizer.nextToken();
            int num = Integer.parseInt(tokenizer.nextToken());
            if (op.equals("+")) sum += num;
            else sum -= num;
        }

        return sum;
    }
}
