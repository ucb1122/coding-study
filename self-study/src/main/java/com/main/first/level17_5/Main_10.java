package com.main.first.level17_5;

import java.util.Scanner;

public class Main_10 {

    static int[][] array = {{3,1,9},{7,2,1},{1,0,8}};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean f = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] == 1 && array[i][j] >= 3 && array[i][j] <= 5) {
                    f = true;
                    break;
                }
            }
        }
        if(f) {
            System.out.println("발견");
        } else {
            System.out.println("미발견");
        }
    }
}

// 1.이해 00:34
// 2.설계 00:46
// 3.구현 04:59
// 4.테스트 06:00