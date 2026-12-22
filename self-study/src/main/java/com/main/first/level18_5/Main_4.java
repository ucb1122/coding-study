package com.main.first.level18_5;

import java.util.Scanner;

public class Main_4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        int[] arr2 = new int[5];

        int sum = 0;

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            arr2[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if(arr[i] == arr2[i] && arr[i] == 1) {
                sum++;
            }
        }
        System.out.println(sum + "개");
    }
}

// 1.이해 00:26
// 2.설계 00:40
// 3.구현 02:55
// 4.테스트 03:10