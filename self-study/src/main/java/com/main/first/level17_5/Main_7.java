package com.main.first.level17_5;

import java.util.Scanner;

public class Main_7 {

    int[][] levelTable = {{10, 20},{30, 60},{100,150},{200,300}};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int lev0 = 0;
        int lev1 = 0;
        int lev2 = 0;
        int lev3 = 0;

        for (int i = 0; i < 6; i++) {
            int n = sc.nextInt();
            if (200 <= n && n <= 300) {
                lev3++;
            } else if (100<= n && n <= 150) {
                lev2++;
            }  else if (30<= n && n <= 60) {
                lev1++;
            }  else if (10<= n && n <= 20) {
                lev0++;
            } else {
                continue;
            }
        }

        System.out.println("lev0:"+lev0);
        System.out.println("lev1:"+lev1);
        System.out.println("lev2:"+lev2);
        System.out.println("lev3:"+lev3);
    }
}

// 1.이해 00:46
// 2.설계 01:13
// 3.구현 05:00
// 4.테스트 05:49