package com.main.first.level17_5;

import java.util.Scanner;

public class Main_11 {

    static int[] arr = {3,5,4,2};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] bit = new int[4];
        int sum = 0;

        for (int i = 0; i < 4; i++) {
            bit[i] = sc.nextInt();
            if(bit[i] == 1) {
                sum += arr[i];
            }
        }
        System.out.println(sum);
    }
}

// 1.이해 00:30
// 2.설계 01:28
// 3.구현 02:35
// 4.테스트 02:58