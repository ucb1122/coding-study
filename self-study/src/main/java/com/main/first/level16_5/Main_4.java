package com.main.first.level16_5;

import java.util.Arrays;
import java.util.Scanner;

public class Main_4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        
        arr[0] = sc.nextInt();
        arr[1] = sc.nextInt();

        int product = 0;

        for (int i = 1; i < 5; i++) {
            product = arr[i] * arr[i-1];
            arr[i+1] = product;
        }

        System.out.println(arr[5]);
    }
}

// 1.이해 00:28
// 2.설계 05:00
// 3.구현 06:17
// 4.테스트 10:08