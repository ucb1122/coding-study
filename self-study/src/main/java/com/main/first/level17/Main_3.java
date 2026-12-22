package com.main.first.level17;

import java.util.Scanner;

public class Main_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = {{3,5,9}, {4,2,1}, {1,1,5}};
        int[][] arr2 = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }

        int sum = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(arr2[i][j] == 1) {
                    sum += arr[i][j];
                }
            }
        }

        System.out.println(sum);
    }
}

// 1.이해 01:28
// 2.설계 02:48
// 3.구현 05:03
// 4.테스트 05:29