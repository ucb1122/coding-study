package com.main.first.level22_5;

import java.util.Scanner;

public class Main_7 {

    static Scanner sc = new Scanner(System.in);

    static char[][][] arr = {
            {
                    {' ', '#', ' '},
                    {'#', ' ', '#'},
                    {'#', '#', '#'},
                    {'#', ' ', '#'},
                    {'#', ' ', '#'}
            },
            {
                    {'#', '#', '#'},
                    {'#', ' ', '#'},
                    {'#', '#', '#'},
                    {'#', ' ', '#'},
                    {'#', '#', '#'}
            },
            {
                    {'#', '#', '#'},
                    {'#', ' ', '#'},
                    {'#', ' ', ' '},
                    {'#', ' ', '#'},
                    {'#', '#', '#'}
            },
            {
                    {'#', '#', ' '},
                    {'#', ' ', '#'},
                    {'#', ' ', '#'},
                    {'#', ' ', '#'},
                    {'#', '#', ' '}
            }
    };

    static int col = arr[0].length;
    static int row = arr[0][0].length;

    public static void main(String[] args) {
        int n = sc.nextInt();

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(arr[n][i][j]);
            }
            System.out.println();
        }
    }
}

// 1.이해 00:36
// 2.설계 00:38
// 3.구현 02:17
// 4.테스트 02:30