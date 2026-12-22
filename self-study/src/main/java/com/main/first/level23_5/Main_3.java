package com.main.first.level23_5;

import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);

    static int[][] path = new int[4][4];
    static int[][] arr = new int[3][3];

    int col = path.length;
    int row = path[0].length;

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
                path[i][j] = arr[i][j];
            }
        }

        for (int i = 0; i < 3; i++) {
            path[i][3] = path[i][0] + path[i][1] + path[i][2];
            path[3][i] = path[0][i] + path[1][i] + path[2][i];
            path[3][3] += path[i][i];
        }

        for (int i = 0; i < 4; i++) {
            System.out.println(path[i][0] + " " + path[i][1] + " " + path[i][2] + " " + path[i][3]);
        }
    }
}

// 1.이해 01:30
// 2.설계 03:00
// 3.구현 12:00
// 4.테스트 15:20