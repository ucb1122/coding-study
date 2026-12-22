package com.main.first.level19;

import java.util.Scanner;

public class Main_2 {

    static int[][] map = {
        {3, 3, 5, 3, 1},
        {2, 2, 4, 2, 6},
        {4, 9, 2, 3, 4},
        {1, 1, 1, 1, 1},
        {3, 3, 5, 9, 2}
    };

    static int[] dx = {-1,1,-1,1};
    static int[] dy = {-1,1,1,-1};


    static int col = map.length;
    static int row = map[0].length;


    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);

        int dx = 0;
        int dy = 0;

        int max = 0;
        int maxX = 0;
        int maxY = 0;

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                int result = sum(i, j);
                if (result > max) {
                    max = result;
                    maxX = j;
                    maxY = i;
                }
            }
        }
        System.out.println(maxX + " " + maxY);
    }

    public static int sum(int x, int y) {

        int sum = 0;

        for (int i = 0; i < 4; i++) {

            int nx = x;
            int ny = y;

            nx += dx[i];
            ny += dy[i];

            if(nx < 0 || nx >= row || ny < 0 || ny >= col) {
                continue;
            }

            sum += map[ny][nx];
        }
        return sum;
    }
}

// 1.이해 00:39
// 2.설계 03:21
// 3.구현 11:13
// 4.테스트 28:30