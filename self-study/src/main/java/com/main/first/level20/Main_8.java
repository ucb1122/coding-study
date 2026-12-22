package com.main.first.level20;

import java.util.Scanner;

public class Main_8 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = sc.nextInt();
        recursion(n);
    }

    public static void recursion(int x) {
        if(x <= 0) {
            return;
        }
        int n = x/2;
        recursion(n);
        System.out.print(x + " ");
    }
}

// 1.이해 00:47
// 2.설계 01:00
// 3.구현 03:00
// 4.테스트 03:19