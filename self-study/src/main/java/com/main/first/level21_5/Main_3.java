package com.main.first.level21_5;

import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String str = sc.next();

        char ch1 = sc.next().charAt(0);
        char ch2 = sc.next().charAt(0);

        int len = str.length();
        char[] arr = str.toCharArray();

        for (int i = 0; i < len; i++) {
            char c = str.charAt(i);
            if (c == ch1 || c == ch2) {
                if (i - 1 >= 0) {
                    arr[i - 1] = '#';
                }
                if (i + 1 < len) {
                    arr[i + 1] = '#';
                }
            }
        }
        System.out.println(new String(arr));
    }
}

// 1.이해 01:00
// 2.설계 01:39
// 3.구현 07:46
// 4.테스트 08:50