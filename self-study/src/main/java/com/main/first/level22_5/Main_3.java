package com.main.first.level22_5;

import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);
    static char[][][] arr = new char[3][3][3];

    public static void main(String[] args) {
        char ch = sc.next().charAt(0);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    arr[i][j][k] = ch;
                    System.out.print(arr[i][j][k]);
                }
                System.out.println();
            }
            System.out.println();
            ch++;
        }
    }
}

// 1.이해 00:30
// 2.설계 01:00
// 3.구현 02:47
// 4.테스트 03:00