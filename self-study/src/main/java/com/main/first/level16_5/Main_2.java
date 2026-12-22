package com.main.first.level16_5;

import java.util.Arrays;
import java.util.Scanner;

public class Main_2 {

    public static void main(String[] args) {
        char[][] arr = new char[6][3];
        char start = 'A';

        for (int x=2; x>=0; x--) {
            for (int y=5; y>=0; y--) {

                arr[y][x] = start;
                start++;
            }
        }

        // System.out.println(Arrays.toString(arr[0]));

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println(arr[x][y]);
    }
}

// 1.이해 01:45
// 2.설계 05:17
// 3.구현 14:00
// 4.테스트 14:28