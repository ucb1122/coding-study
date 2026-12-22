package com.main.first.level16;

import java.util.Scanner;

public class Main_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];

        for (int i = 0; i < 6; i++) {
            int n = sc.nextInt();
            arr[i] = n;
        }

        int index = 0;
        for (int i = 1; i < 6; i++) {
            arr[i] = arr[index] + arr[i];
            index++;
        }

        for (int i = 0; i < 6; i++) {
            System.out.print(arr[i]);
            System.out.print(" ");
        }
    }
}

//07:45