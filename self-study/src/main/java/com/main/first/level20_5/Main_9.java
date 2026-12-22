package com.main.first.level20_5;

import java.util.Scanner;

public class Main_9 {

    static Scanner sc = new Scanner(System.in);

    static int[][] arr = {
            {3, 5, 4, 2, 5},
            {3, 3, 3, 2, 1},
            {3, 2, 6, 7, 8},
            {9, 1, 1, 3, 2}
    };

    static int col = arr.length;
    static int row = arr[0].length;

    static int maxSum = 0;
    static int maxX = 0;
    static int maxY = 0;

    public static void main(String[] args) {
        int y = sc.nextInt();
        int x = sc.nextInt();

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {

                maxSum(i, j, y, x);
            }

        }
        System.out.println("(" + maxY + "," + maxX + ")");
    }

    public static void maxSum(int ny, int nx, int y, int x) {
        int sum = 0;
        int gy = ny + y;
        int gx = nx + x;

        if(gy > col || gx > row) {
            return;
        }

        for (int i = ny; i < gy; i++) {
            for (int j = nx; j < gx; j++) {
                if(i < 0 || i >= col || j < 0 || j >= row) {
                    continue;
                }
                sum += arr[i][j];
            }
        }
        if (maxSum < sum) {
            maxSum = sum;
            maxY = ny;
            maxX = nx;
        }
    }
}

// 1.이해 13:00
// 2.설계 16:30
// 3.구현 40:58
// 4.테스트 46:03