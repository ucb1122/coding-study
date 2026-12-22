package com.main.first.level22;

import java.util.Scanner;

public class Main_8 {

    static int[][][] arr = {
            {
                    {2, 4},
                    {1, 5}
            },
            {
                    {2, 3},
                    {3, 6}
            },
            {
                    {7, 3},
                    {1, 5}
            }
    };

    static Scanner sc = new Scanner(System.in);
    static int maxV = Integer.MIN_VALUE;
    static int minV = Integer.MAX_VALUE;

    public static void main(String[] args) {
        int n = sc.nextInt();

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if(arr[n][i][j] > maxV) {
                    maxV = arr[n][i][j];
                }

                if(arr[n][i][j] < minV) {
                    minV = arr[n][i][j];
                }
            }
        }
        System.out.println("MAX=" + maxV);
        System.out.print("MIN=" + minV);
    }
}

// 1.이해 00:32
// 2.설계 00:50
// 3.구현 03:26
// 4.테스트 04:03