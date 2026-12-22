package com.main.first.level22_5;

import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int first = sc.nextInt();
        int second = sc.nextInt();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 3; k++) {
                    if(j == 0) {
                        System.out.print(first + " ");
                    } else {
                        System.out.print(second + " ");
                    }
                }
                System.out.println();
            }
            System.out.println();
        }

    }
}

// 1.이해 00:30
// 2.설계 00:40
// 3.구현 03:00
// 4.테스트 03:28