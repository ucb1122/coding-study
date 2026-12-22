package com.main.first.level23_5;

import java.util.Scanner;

public class Main_2 {

    static Scanner sc = new Scanner(System.in);
    static char[][] arr = new char[3][4];
    static int[][] p = new int[3][2];
    static int[] dy = {-1, 1, 0, 0};
    static int[] dx = {0, 0, -1, 1};
    static boolean b = true;

    static int col = arr.length;
    static int row = arr[0].length;

    public static void main(String[] args) {

        for (int i = 0; i < 3; i++) {
            int y = sc.nextInt();
            int x = sc.nextInt();
            arr[y][x] = '#';
            p[i][0] = y;
            p[i][1] = x;
        }

        for(int[] a : p) {
            run(a[0], a[1]);
        }

        System.out.println(b? "안전" : "위험");
    }

    public static void run(int y, int x) {
        for (int i = 0; i < 4; i++) {
            int ny = y + dy[i];
            int nx = x + dx[i];

            while (ny >= 0 && ny < col && nx >= 0 && nx < row) {
                if (arr[ny][nx] == '#') {
                    b = false;
                    return;
                }
                ny += dy[i];
                nx += dx[i];
            }
        }
    }
}

// 1.이해 00:36
// 2.설계 01:46
// 3.구현 23:00
// 4.테스트 35:37