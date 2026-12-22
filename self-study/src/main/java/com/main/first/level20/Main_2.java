package com.main.first.level20;

import java.util.Scanner;

public class Main_2 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int n = sc.nextInt();

        recursion(n);
    }

    public static void recursion(int n) {
        System.out.println(n);
        if(n == 0) {
            return;
        }
        recursion(n - 1);
        System.out.println(n);
    }
}

// 1.이해 00:06
// 2.설계 00:09
// 3.구현 02:15
// 4.테스트 02:45