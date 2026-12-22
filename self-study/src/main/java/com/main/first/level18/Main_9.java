package com.main.first.level18;

import java.util.Arrays;
import java.util.Scanner;

public class Main_9 {

    static int[][] apt = {
        {15, 18, 17},
        {4, 6, 9},
        {10, 1, 3},
        {7, 8, 9},
        {15, 2, 6}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[3];

        for (int i = 0; i < 3; i++) {
            arr[i] = sc.nextInt();
        }

        int f = 5;

        for (int[] arr2 : apt) {
            if (Arrays.toString(arr2).equals(Arrays.toString(arr))) {
                System.out.print(f + "층");
                break;
            } else {
                f--;
            }
        }
    }
}

// 1.이해 00:34
// 2.설계 03:05
// 3.구현 09:29
// 4.테스트 10:30