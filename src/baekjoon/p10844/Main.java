package baekjoon.p10844;

import java.util.*;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[][] array = new int[N+1][10];
        int solution = 0;
        final int MOD = 1000000000;

        array[1][0] = 0;
        for(int i=1; i<10; i++){
            array[1][i] = 1;
        }

        for(int r=2; r<N+1; r++){
            for(int c=0; c<10; c++){
                if(c == 0)
                    array[r][c] = array[r-1][c+1];
                else if(c == 9)
                    array[r][c] = array[r-1][c-1];
                else
                    array[r][c] = (array[r-1][c-1] + array[r-1][c+1]) % MOD;
            }
        }

        for(int i=0; i<10; i++){
            solution = (solution + array[N][i]) % MOD;
        }
        System.out.println(solution);
    }
}
