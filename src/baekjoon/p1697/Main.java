package baekjoon.p1697;

import java.util.*;


public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();

        int solution = bfs(N, K);

        System.out.println(solution);
    }

    private static int bfs(int start, int target){
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[100001];
        queue.offer(start);
        int count = 0;

        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i=0; i<size; i++){
                int cur = queue.poll();

                if(cur < 0 || cur > 100000)
                    continue;

                if(visited[cur])
                    continue;

                visited[cur] = true;

                if(cur == target)
                    return count;


                queue.offer(cur - 1);
                queue.offer(cur + 1);
                queue.offer(cur * 2);
            }
            count++;
        }

        return count;
    }
}
