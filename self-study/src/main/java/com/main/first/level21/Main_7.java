package com.main.first.level21;

import java.util.Scanner;

public class Main_7 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String str = sc.next();
        int len = str.length();

        recursion(len);
    }

    public static void recursion(int n) {
        if(n == 1) {
            System.out.print(1 + " ");
            return;
        }

        System.out.print(n + " ");
        recursion(n -1);
        System.out.print(n + " ");
    }
}

// 1.이해 00:16
// 2.설계 00:40
// 3.구현 02:30
// 4.테스트 11:00