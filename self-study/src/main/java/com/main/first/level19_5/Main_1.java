package com.main.first.level19_5;

import java.util.Arrays;
import java.util.Scanner;

public class Main_1 {

    static int a;
    static int b;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        BBQ(a, b);
    }

    public static void BBQ(int a, int b) {
        int[] arr = new int[5];
        for (int i = 0; i < 5; i++) {
            int n = sc.nextInt();
            arr[i] = n;
        }

        Arrays.sort(arr);
        System.out.println("a="+ arr[4]);
        System.out.print("b="+ arr[0]);
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00