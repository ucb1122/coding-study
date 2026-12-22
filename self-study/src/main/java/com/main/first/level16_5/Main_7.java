package com.main.first.level16_5;

import java.util.Scanner;

public class Main_7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[7][4];

        int n = 1;

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = n;
                n++;
            }
        }

        int[] remove = new int[3];

        for (int i = 0; i < 3; i++) {
            remove[i] = sc.nextInt();
        }

        for (int i = 0; i < 7; i++) {
            if (remove[0] == i || remove[1] == i || remove[2] == i) {
                System.out.println("0 0 0 0");
                continue;
                }

                for (int j = 0; j < 4; j++) {
                    System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00