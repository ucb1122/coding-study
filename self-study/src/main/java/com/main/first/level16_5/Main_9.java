package com.main.first.level16_5;

import java.util.Scanner;

public class Main_9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        char ch = sc.next().charAt(0);

        for (int z = 0; z<2; z++) { // 단락 반복
            for (int i = 0; i < n1; i++) {
                for (int j = 0; j < n2; j++) {
                    System.out.print(ch);
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}

// 1.이해 00:19
// 2.설계 01:30
// 3.구현 04:05
// 4.테스트 04:20