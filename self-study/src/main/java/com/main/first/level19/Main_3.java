package com.main.first.level19;

import java.util.Arrays;
import java.util.Scanner;

public class Main_3 {

    static String[][] arr = new String[4][5];
    static int col = arr.length;
    static int row = arr[0].length;

    static int[] dy = {-1, -1,  0,  1,  1,  1,  0, -1};
    static int[] dx = { 0,  1,  1,  1,  0, -1, -1, -1};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                arr[i][j] = "_";
            }
        }

        for (int i = 0; i < 2; i++) {
            int y = sc.nextInt();
            int x = sc.nextInt();
            boom(y,x);
        }

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void boom(int y, int x) {

        for (int i = 0; i < 8; i++) {

            int nx = x;
            int ny = y;

            nx += dx[i];
            ny += dy[i];

            if(nx < 0 || nx >= row || ny < 0 || ny >= col) {
                continue;
            }

            if(arr[ny][nx].equals("_")) {
                arr[ny][nx] = "#";
            }
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00