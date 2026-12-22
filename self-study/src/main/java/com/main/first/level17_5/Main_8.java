package com.main.first.level17_5;

import java.util.*;

public class Main_8 {

    static int[][] map = {{3, 55, 42},{-5, -9, -10}};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] pix = new int[2][2];
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                pix[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                set.add(map[i][j]);
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (set.contains(pix[i][j])) {
                    System.out.print("Y");
                } else {
                    System.out.print("N");
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

// 1.이해 00:44
// 2.설계 03:20
// 3.구현 13:40
// 4.테스트 00:00