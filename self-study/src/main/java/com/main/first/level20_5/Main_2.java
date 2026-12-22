package com.main.first.level20_5;

import java.util.Scanner;

public class Main_2 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String str = sc.next();
        int len = str.length();

        for (int start = len - 1; start >= 0; start--) {
            for (int idx = start; idx < len; idx++) {
                System.out.print(str.charAt(idx));
            }
            System.out.println();
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00