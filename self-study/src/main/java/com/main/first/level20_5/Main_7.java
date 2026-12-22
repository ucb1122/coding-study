package com.main.first.level20_5;

import java.util.Scanner;

public class Main_7 {

    static Scanner sc = new Scanner(System.in);
    static int index = 1;
    public static void main(String[] args) {
        String str = sc.next();
        int len = str.length();
        for (int i = 0; i <= len - 1; i++) {
            for (int j = 0; j < index; j++) {
                System.out.print(str.charAt(j));
            }
            System.out.println();
            index++;
        }
    }
}

// 1.이해 00:18
// 2.설계 00:30
// 3.구현 02:09
// 4.테스트 04:00