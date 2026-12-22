package com.main.first.level21_5;

import java.util.Scanner;

public class Main_1 {

    static Scanner sc = new Scanner(System.in);

    static char[][] arr = new char[4][3];
    static int[] dy = {-1, 1, 0, 0};
    static int[] dx = {0, 0, -1, 1};
    static int col = arr.length;
    static int row = arr[0].length;
    static boolean[][] visited = new boolean[col][row];
    static int minCount = Integer.MAX_VALUE;
    public static void main(String[] args) {

        for (int i = 0; i < 4; i++) {
            String str = sc.next();
            arr[i][0] = str.charAt(0);
            arr[i][1] = str.charAt(1);
            arr[i][2] = str.charAt(2);
        }

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                visited[i][j] = false;
            }
        }

        int count = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if(arr[i][j] == 'A') {
                    check(i, j, count, visited);
                    break;
                }
            }
        }
        System.out.println(minCount);
    }

    public static void check(int y, int x, int count, boolean[][] visited) {

        visited[y][x] = true;

        if(arr[y][x] == 'B') {
            if (minCount > count){
                minCount = count;
            }
            visited[y][x] = false;
            return;
        }

        for (int i = 0; i < 4; i++) {

            int ny = y + dy[i];
            int nx = x + dx[i];

            if (ny < 0 || ny >= col || nx < 0 || nx >= row ) {
                continue;
            }

            if(!visited[ny][nx]) {
                check(ny, nx, count + 1, visited);
            }
        }
        visited[y][x] = false;
    }
}

// 1.이해 00:34
// 2.설계 06:41
// 3.구현 49:08
// 4.테스트 51:40