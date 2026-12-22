package com.main.first.level19_5;

import java.util.Scanner;

public class Main_6 {

    static char[][] map = {
            {'A', 'B', 'G', 'K'},
            {'T', 'T', 'A', 'B'},
            {'A', 'C', 'C', 'D'}
    };

    static char[][] arr = new char[2][2];

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        for (int i = 0; i < 2; i++) {
            String str = sc.next();
            arr[i][0] = str.charAt(0);
            arr[i][1] = str.charAt(1);
        }

        int count = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                if (map[i][j] == arr[0][0] &&
                        map[i][j + 1] == arr[0][1] &&
                        map[i + 1][j] == arr[1][0] &&
                        map[i + 1][j + 1] == arr[1][1]) {
                    count++;
                }
            }
        }

        if (count == 0) {
            System.out.println("미발견");
        } else {
            System.out.println("발견(" + count + "개)");
        }
    }
}

// 1.이해 00:50
// 2.설계 02:17
// 3.구현 07:17
// 4.테스트 08:15