package com.main;

import java.util.Arrays;
import java.util.Scanner;

public class Main_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째: ");
        int[] a = new int[4];

        for (int i = 0; i < 4; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("두 번째: ");

        int[] b = new int[4];

        for (int i = 0; i < 4; i++) {
            b[i] = sc.nextInt();
        }

        int[] answer = new int[4];

        int index = 3;
        for (int i = 0; i < 4; i++) {
            answer[i] += a[i] + b[index];
            index--;
        }

        for (int i = 0; i < 4; i++) {
            System.out.print(answer[i]);
            System.out.print(" ");
        }
    }
}
