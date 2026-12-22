package com.main.first.level19_5;

import java.util.Scanner;

public class Main_7 {

    static int[][] map = {
            {3,5,1},
            {3,8,1},
            {1,1,5}
    };

    static int[][] arr = new int[2][2];

    static int max = 0;
    static int maxX = 0;
    static int maxY = 0;

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        bitarray(arr);

        System.out.println("(" + maxY + "," + maxX + ")");
    }

    public static void bitarray(int[][] arr){

        for (int i = 0; i < 2; i++) {

            for (int j = 0; j < 2; j++) {

                int sum = 0;

                if(arr[0][0] != 0) {
                    sum += map[i][j];
                }

                if(arr[0][1] != 0) {
                    sum += map[i][j+1];
                }

                if(arr[1][0] != 0) {
                    sum += map[i+1][j];
                }

                if(arr[1][1] != 0) {
                    sum += map[i+1][j+1];
                }

                if (sum > max) {
                    max = sum;
                    maxX = j;
                    maxY = i;
                }
            }
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00