package com.main.first.level19_5;

import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);

    static int[][] arr = new int[4][4];


    public static void main(String[] args) {

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = 0;
            }
        }

        for (int i = 0; i < 3; i++) {
            String str = sc.next();
            int n = sc.nextInt();

            if(str.equals("G")) {
                r(str, n);
            } else {
                c(str, n);
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void c(String str , int n ) {
        arr[0][n] = 1;
        arr[1][n] = 1;
        arr[2][n] = 1;
        arr[3][n] = 1;
    }

    public static void r(String str , int n ) {
        arr[n][0] = 1;
        arr[n][1] = 1;
        arr[n][2] = 1;
        arr[n][3] = 1;
    }
}

// 1.이해 00:33
// 2.설계 02:00
// 3.구현 07:13
// 4.테스트 09:06