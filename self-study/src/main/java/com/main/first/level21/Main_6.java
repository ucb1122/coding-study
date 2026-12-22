package com.main.first.level21;

import java.util.Scanner;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);

    static int count = 0;

    public static void main(String[] args) {

        int b = sc.nextInt();
        int level = sc.nextInt();

        recursion(0,b, level);
        System.out.println(count);
    }

    public static void recursion(int now, int b, int level) {

        count++;

        if(now == level) {
            return;
        }
        for (int i = 0; i < b; i++) {
            recursion(now + 1, b, level);
        }
    }
}

// 1.이해 00:13
// 2.설계 00:28
// 3.구현 03:22
// 4.테스트 04:05