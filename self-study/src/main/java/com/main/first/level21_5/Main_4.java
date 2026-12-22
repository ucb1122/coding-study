package com.main.first.level21_5;

import java.util.Arrays;
import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);

    static char[][] arr = new char[4][3];
    static int col = arr.length;
    static int row = arr[0].length;
    static int[] swap = new int[2];

    public static void main(String[] args) {

        for (int i = 0; i < col; i++) {
            String str = sc.next();
            for (int j = 0; j < row; j++) {
                arr[i][j] = str.charAt(j);
            }
        }

        for (int i = col - 1; i >= 0; i--) {
            for (int j = row - 1; j >= 0; j--) {
                if( arr[i][j] == '_') {
                    gravity(i, j, i, j);
                } else {
                    continue;
                }
            }
        }
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
    public static void gravity(int y, int x, int startY,int startX ) {
        if(y < 0 || (arr[startY][startX] != '_')) {
            return;
        }

        if((arr[y][x] == '_')) {
            gravity(y - 1, x, startY, startX);
        } else {

            arr[startY][startX] = arr[y][x];
            arr[y][x] = '_';
            return;
        }
    }
}

// 1.이해 00:37
// 2.설계 01:54
// 3.구현 50:43
// 4.테스트 51:30