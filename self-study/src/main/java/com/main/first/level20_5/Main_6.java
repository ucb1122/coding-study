package com.main.first.level20_5;

import java.util.Scanner;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);
    static int[] arr = new int[7];
    static int end = 4;
    public static void main(String[] args) {

        for (int i = 0; i < 7; i++) {
            int n = sc.nextInt();
            arr[i] = n;
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < end; j++) {
                System.out.print(arr[j] + " ");
            }
            end++;
            System.out.println();
        }
    }
}

// 1.이해 00:50
// 2.설계 01:30
// 3.구현 04:19
// 4.테스트 07:45