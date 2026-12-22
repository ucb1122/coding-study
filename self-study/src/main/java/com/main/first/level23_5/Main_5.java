package com.main.first.level23_5;

import java.util.Scanner;

public class Main_5 {

    static Scanner sc = new Scanner(System.in);
    static int[] arr = new int[8];

    public static void main(String[] args) {
        for (int i = 0; i < 8; i++) {
            arr[i] = sc.nextInt();
        }

        int pivot = arr[0];
        int a = 1;
        int b = arr.length - 1;

        while (true) {
            while (a < arr.length && arr[a] <= pivot) {
                a++;
            }

            while (b > 0 && arr[b] > pivot) {
                b--;
            }

            if (a >= b) {
                break;
            }

            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
        }

        arr[0] = arr[b];
        arr[b] = pivot;

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

// 1.이해 02:28
// 2.설계 03:04
// 3.구현 12:32
// 4.테스트 13:40