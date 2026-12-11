package baekjoon.p1012;
import java.util.*;

public class Main {
    private static boolean[][] visited;
    private static int[][] array;
    private static int count = 0;
    private static int M;
    private static int N;

    private static int[] dc = {1, 0, -1, 0};
    private static int[] dr = {0, 1, 0, -1};

    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for(int test_case=1; test_case<=T; test_case++){
            M = sc.nextInt(); // 가로길이 = X = 열 = [][X]
            N = sc.nextInt(); // 세로길이 = Y = 행 = [Y][]
            int K = sc.nextInt();

            array = new int[N][M];
            visited = new boolean[N][M];

            for(int i=0; i<K; i++){
                int x = sc.nextInt();
                int y = sc.nextInt();
                array[y][x] = 1;
            }

            for(int i=0; i<N; i++){
                for(int j=0; j<M; j++){

                    if(visited[i][j] || array[i][j] == 0)
                        continue;

                    int[] coordinate = {j, i}; // {X , Y}

                    bfs(coordinate);
                }
            }
            System.out.println(count);
            count = 0;
        }

    }

    private static void bfs(int[] start){
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(start);

        visited[start[1]][start[0]] = true;

        while(!queue.isEmpty()){
            int[] cur = queue.poll();

            if(array[cur[1]][cur[0]] == 0)
                continue;

            for(int i=0; i<4; i++){
                int curX = cur[0];
                int curY = cur[1];
                int nextX = curX + dc[i];
                int nextY = curY + dr[i];

                if(nextX >= M || nextX < 0 || nextY >= N || nextY < 0)
                    continue;

                if(visited[nextY][nextX])
                    continue;

                if(array[nextY][nextX] == 0)
                    continue;

                queue.offer(new int[]{nextX, nextY});
                visited[nextY][nextX] = true;

            }
        }

        count++;

    }




}
