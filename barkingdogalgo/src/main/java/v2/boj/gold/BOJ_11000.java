package v2.boj.gold;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ_11000 {

    static class Class implements Comparable<Class> {
        int start;
        int end;

        public Class(int start, int end){
            this.start = start;
            this.end = end;
        }

        @Override
        public int compareTo(Class o) {
            return Integer.compare(this.start, o.start);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        int[][] classes = new int[n][2];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            classes[i][0] = Integer.parseInt(st.nextToken());
            classes[i][1] = Integer.parseInt(st.nextToken());
        }

        System.out.println(solution(classes));
        br.close();
    }

    static int solution(int[][] classes) {
        List<Class> list = new ArrayList<>();
        for(int i=0; i<classes.length; i++){
            list.add(new Class(classes[i][0], classes[i][1]));
        }

        Collections.sort(list);

        PriorityQueue<Integer> endtimes = new PriorityQueue<>();

        for(int i=0; i< list.size(); i++){
            Class now = list.get(i);
            if(endtimes.isEmpty()){
                endtimes.add(now.end);
                continue;
            }

            if(endtimes.peek() <= now.start){
                endtimes.poll();
                endtimes.add(now.end);
            }else{
                endtimes.add(now.end);
            }
        }

        return endtimes.size();
    }
}
