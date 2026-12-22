package com.main.first.level16_5;

import java.util.Scanner;

public class Main_1{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt();
        int end = sc.nextInt();
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = start; j <= end; j++) {
                System.out.print(j);
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

// 1.이해 00:10
// 2.설계 01:45
// 3.구현 04.30
// 4.테스트 05:03