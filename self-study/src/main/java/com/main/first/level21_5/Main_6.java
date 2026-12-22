package com.main.first.level21_5;

import java.util.Scanner;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);

    static int[][] arr = {
            {1, 5, 3},
            {4, 5, 5},
            {3, 3, 5},
            {4, 6, 2}
    };

    public static void main(String[] args) {

        int x = sc.nextInt();
        int y = sc.nextInt();
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if(Math.min(x,y) <= arr[i][j] && Math.max(x,y) >= arr[i][j] ) {
                    arr[i][j] = 0;
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if(arr[i][j] == 0) {
                    System.out.print("# ");
                } else {
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}

// 1.이해 00:22
// 2.설계 01:30
// 3.구현 04:55
// 4.테스트 07:09