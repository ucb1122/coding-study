package com.main.first.level19;

import java.util.Scanner;

public class Main_8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int max = 0;
        int maxX = 0;
        int maxY = 0;

        int[][] arr = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j]= sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                int sum = arr[i][j] + arr[i][j+1] + arr[i][j+2] +
                arr[i+1][j] + arr[i+1][j+1] + arr[i+1][j+2];
                if (max < sum) {
                    max = sum;
                    maxX = i;
                    maxY = j;
                }
            }
        }

        System.out.println( "(" + maxX + "," + maxY + ")");
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00