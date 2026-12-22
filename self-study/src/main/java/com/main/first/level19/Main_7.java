package com.main.first.level19;

import java.util.Scanner;

public class Main_7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] answer = new int[4][3];

        for (int i = 0; i < 4; i++) {
            int y = sc.nextInt();
            int x = sc.nextInt();

            answer[y][x] = 5;
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if(answer[i][j] != 5) {
                    answer[i][j] = 0;
                    System.out.print(answer[i][j] + " ");
                } else {
                    System.out.print(answer[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00