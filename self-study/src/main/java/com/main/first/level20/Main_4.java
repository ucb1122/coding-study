package com.main.first.level20;

import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);
    static int count = 0;
    public static void main(String[] args) {
        int n = sc.nextInt();
        recursion(n);
    }
    public static void recursion(int n) {
        if(count >= 3) {
            System.out.print(n + " ");
            return;
        }
        count++;
        recursion(n + 2);
        System.out.print(n + " ");
    }
}

// 1.이해 00:04
// 2.설계 00:10
// 3.구현 03:00
// 4.테스트 03:18