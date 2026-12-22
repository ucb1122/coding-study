package com.main.first.level21_5;

import java.util.Scanner;

public class Main_2 {

    static Scanner sc = new Scanner(System.in);

    static int[][] arr = {
            {3, 4, 1, 5},
            {3, 4, 1, 3},
            {5, 2, 3, 6}
    };

    static int [] sum = new int[4];
    static int col = arr.length;
    static int row = arr[0].length;


    public static void main(String[] args) {
        int index = sc.nextInt();
        for (int i = 0; i < row; i++) {
            sum[i] = arr[0][i] + arr[1][i] + arr[2][i];
        }

        System.out.println(sum[index]);
    }
}

// 1.이해 00:27
// 2.설계 00:39
// 3.구현 02:16
// 4.테스트 015:00