package com.main.first.level19_5;

import java.util.Scanner;

public class Main_2 {

    static int[][] arr = new int[5][4];

    static Scanner sc = new Scanner(System.in);

    static int[] dy = {-1, -1, -1,  0, 0,  1, 1, 1};
    static int[] dx = {-1,  0,  1, -1, 1, -1, 0, 1};

    static int col = arr.length;
    static int row = arr[0].length;

    public static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        boolean b = true;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                if (arr[i][j] == 1 && !check(i, j)) {
                    b = false;
                    break;
                }
            }
            if(!b) {
                break;
            }
        }
        System.out.println(b? "안정된 상태" : "불안정한 상태");
    }

    public static boolean check(int y, int x) {

        for (int i = 0; i < 8; i++) {

            int nx = x + dx[i];
            int ny = y + dy[i];

            if(nx < 0 || nx >= row || ny < 0 || ny >= col) {
                continue;
            }

            if (arr[ny][nx] != 0) {
                return false;
            }
        }
        return true;
    }
}

// 1.이해 00:34
// 2.설계 01:06
// 3.구현 16:11
// 4.테스트 24:55