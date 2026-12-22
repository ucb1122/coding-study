package com.main.first.level22_5;

import java.util.Scanner;

public class Main_5 {

    static Scanner sc = new Scanner(System.in);

    static int[][] map = {
            {3, 5, 4, 2, 2, 3},
            {1, 3, 3, 3, 4, 2},
            {5, 4, 4, 2, 3, 5}
    };

    static char[] price = {'T', 'P', 'G', 'K', 'C'};

    public static void main(String[] args) {
        char c1 = sc.next().charAt(0);
        int c2 = sc.nextInt();

        int index = 0;
        for (char ch = 'A'; ch <= 'C'; ch++) {
            for (int i = 0; i < 6; i++) {
                if (ch == c1 && i+1 == c2) {
                    int n = map[index][i];
                    System.out.println(price[n - 1]);
                }
            }
            index++;
        }
    }
}

// 1.이해 00:21
// 2.설계 01:25
// 3.구현 05:01
// 4.테스트 10:02