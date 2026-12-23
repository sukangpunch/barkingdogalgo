package v2.boj.silver;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ_11053 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());
        int[] arr = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        System.out.println(solution(arr));
        br.close();
    }

    static int solution(int[] arr) {
        int size = arr.length;
        int [] dp = new int[size];

        dp[0] = 1;

        for(int i=1; i<size; i++){
            int maxLen = 0;
            for(int j=0; j<i; j++){
                if(arr[i] > arr[j] && maxLen < dp[j]){
                    maxLen = dp[j];
                }
            }
            if(maxLen == 0){
                dp[i] = 1;
            }else{
                dp[i] = maxLen + 1;
            }
        }

        Arrays.sort(dp);

        return dp[size-1];
    }
}
