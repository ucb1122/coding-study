package com.main.first.level19_5;

import java.util.Arrays;
import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[][] arr = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = 0;
            }
        }

        int [] input = new int[4];

        for (int i = 0; i < 4; i++) {
            int n = sc.nextInt();
            input[i] = n;
        }

        Arrays.sort(input);

        int count = 1;
        for (int i = 1; i <= 16; i++) {
            for (int j = 0; j < 4; j++) {
                if(input[j] == i) {
                    int p = i - 1;
                    int r = p / 4;
                    int c = p % 4;
                    arr[r][c] = count;
                    count++;
                }
            }
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

// 1.이해 00:40
// 2.설계 05:02
// 3.구현 16:19
// 4.테스트 28:10