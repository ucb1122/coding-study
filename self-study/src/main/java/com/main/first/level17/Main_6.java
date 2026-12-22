package com.main.first.level17;

import java.util.Scanner;

public class Main_6 {

    static int[][] first = {{0,0,0,1},{1,1,0,1},{1,0,0,1},{1,1,1,1}};
    static int[][] second = {{1,1,1,1},{1,0,1,1},{1,0,0,0},{1,0,0,0}};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (first[i][j] == 1 || second[i][j] == 1) {
                    arr[i][j] = 1;
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (arr[i][j] == 0) {
                    System.out.println("("+i+","+j+")");
                }
            }
        }
    }
}

// 1.이해 00:16
// 2.설계 01:52
// 3.구현 06:57
// 4.테스트 07:09