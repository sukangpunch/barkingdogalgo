package v2.boj.gold;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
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
        Arrays.sort(houses);

        return binarySearch(0, houses[houses.length-1], c, houses);
    }

    private static int binarySearch(int start, int end, int c, int [] houses) {

        int result = 0;
        while(start <= end){
            int mid = (start + end)/2;
            int cnt = check(mid, houses);

            if(cnt >= c){
                result = mid;
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }

        return result;
    }

    private static int check(int range, int [] houses){

        int cnt = 1;
        int next = houses[0] + range;
        for(int i=1; i<houses.length; i++){
            if(houses[i] >= next){
                next = houses[i] + range;
                cnt++;
            }
        }

        return cnt;
    }
}
