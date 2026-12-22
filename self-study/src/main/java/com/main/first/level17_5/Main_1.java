package com.main.first.level17_5;

import java.util.Scanner;

public class Main_1 {

    static int[] arr = { 3, 4, 1, 1, 2, 6, 8, 7, 8, 9, 10 };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        getSum(n);
    }

    public static void getSum(int index) {
        int sum = 0;

        for (int i = index; i < index + 5; i++) {
            sum += arr[i];
        }

        System.out.println(sum);
    }
}

// 1.이해 00:16
// 2.설계 00:30
// 3.구현 03:27
// 4.테스트 04:10