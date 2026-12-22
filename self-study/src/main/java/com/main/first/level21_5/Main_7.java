package com.main.first.level21_5;

import java.util.Scanner;

public class Main_7 {

    static Scanner sc = new Scanner(System.in);

    static int[][] arr = {
            {0, 0, 0, 0, 0, 0, 0},
            {0, 0, 2, 0, 2, 0, 0},
            {0, 2, 1, 0, 1, 2, 0},
            {0, 0, 2, 1, 2, 0, 0},
            {0, 0, 1, 2, 0, 2, 0},
            {0, 2, 2, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0}
    };

    static int col = arr.length;
    static int row = arr[0].length;

    static int[] dy = {-1, 1, 0, 0};
    static int[] dx = {0, 0, -1, 1};

    static int totalCount = 0;

    public static void main(String[] args) {
        int y = sc.nextInt();
        int x = sc.nextInt();

        arr[y][x] = 2;

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                if(arr[i][j]== 1) {
                    int count = 4;
                    check(i, j, count);
                }
            }
        }
        System.out.println(totalCount);
    }
    public static void check(int y, int x, int count) {
        for (int i = 0; i < 4; i++) {
            int ny = y + dy[i];
            int nx = x + dx[i];

            if(ny < 0 || ny >= col || nx < 0 || nx >= row ) {
                continue;
            }

            if(arr[ny][nx] == 2) {
                count--;
            }
        }

        if(count == 0) {
            totalCount++;
        }
    }
}

// 1.이해 02:07
// 2.설계 04:00
// 3.구현 12:00
// 4.테스트 14:10