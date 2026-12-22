package com.main.first.level20;

import java.util.Scanner;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int start = sc.nextInt();
        int end = sc.nextInt();

        recursion(start, end);
    }

    public static void recursion(int start, int end) {
        if(start == end) {
            System.out.print(start + " ");
            return;
        }

        System.out.print(start + " ");

        recursion(start + 1, end);

        System.out.print(start + " ");
    }
}

// 1.이해 00:01
// 2.설계 00:36
// 3.구현 02:30
// 4.테스트 03:00