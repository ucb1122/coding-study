package com.main.first.level20_5;

import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);

    static int[][] arr1 = new int[4][4];
    static int[][] arr2 = new int[4][4];
    static boolean b = false;

    public static void main(String[] args) {

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int n = sc.nextInt();
                arr1[i][j] = n;
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int n = sc.nextInt();
                arr2[i][j] = n;
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if(arr1[i][j] == 1 && arr2[i][j] == 1) {
                    b = true;
                    break;
                }
                if(b) break;
            }
        }
        System.out.println(b? "걸리다": "걸리지않다");
    }
}

// 1.이해 00:13
// 2.설계 00:30
// 3.구현 04:22
// 4.테스트 05:00