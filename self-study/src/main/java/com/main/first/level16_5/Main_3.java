package com.main.first.level16_5;

import java.util.Arrays;
import java.util.Scanner;

public class Main_3 {

    public static void main(String[] args) {
        int[][] arr = new int[2][3];

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int[] min = minN(arr);
        int[] max = maxN(arr);

        System.out.println("(" + max[0] + "," + max[1] + ")");
        System.out.println("(" + min[0] + "," + min[1] + ")");
    }

    public static int[] minN(int[][] arr) {
        int num = arr[0][0];
        int nx = 0;
        int ny = 0;
        int[] arr2 = new int[2];

        for(int i = 0; i < 2; i++) {
            for (int j = 1; j < 3; j++) {
                if (arr[i][j] < num) {
                    num = arr[i][j];
                    ny = i;
                    nx = j;
                }
            }
        }
        arr2[0] = ny;
        arr2[1] = nx;

        // System.out.println(Arrays.toString(arr2));

        return arr2;
    }

    public static int[] maxN(int[][] arr) {
        int num = arr[0][0];
        int nx = 0;
        int ny = 0;
        int[] arr2 = new int[2];

        for(int i = 0; i < 2; i++) {
            for (int j = 1; j < 3; j++) {
                if (arr[i][j] > num) {
                    num = arr[i][j];
                    ny = i;
                    nx = j;
                }
            }
        }
        arr2[0] = ny;
        arr2[1] = nx;

        // System.out.println(Arrays.toString(arr2));

        return arr2;
    }
}

// 1.이해 00:21
// 2.설계 02:26
// 3.구현 19:24
// 4.테스트 21:51