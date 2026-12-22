package com.main.first.level22_5;

import java.util.Scanner;

public class Main_1 {

    static char[][][] arr = {
            {
                    {'A', 'T', 'B'},
                    {'C', 'C', 'B'}
            },
            {
                    {'A', 'A', 'A'},
                    {'B', 'B', 'C'}
            }
    };

    static Scanner sc = new Scanner(System.in);
    static boolean b = false;
    public static void main(String[] args) {
        char ch = sc.next().charAt(0);

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 3; k++) {
                    if (arr[i][j][k] == ch) {
                        b = true;
                        break;
                    }
                    if (b) break;
                }
                if (b) break;
            }
            if (b) break;
        }
        System.out.println(b == true ? "발견" : "미발견");
    }
}

// 1.이해 00:07
// 2.설계 00:48
// 3.구현 05:00
// 4.테스트 05:20