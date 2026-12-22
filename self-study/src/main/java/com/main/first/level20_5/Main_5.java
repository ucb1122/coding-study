package com.main.first.level20_5;

import java.util.Scanner;

public class Main_5 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char ch = sc.next().charAt(0);

        for (int i = -3; i <= 3; i++) {
            char c = (char) (ch + i);

            if (c < 'A') {
                c += 26;
            } else if (c > 'Z') {
                c -= 26;
            }
            System.out.print(c);
        }
        System.out.println();
    }
}

// 1.이해 00:52
// 2.설계 02:11
// 3.구현 10:30
// 4.테스트 11:04