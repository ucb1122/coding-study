package com.main.first.level17_5;

import java.util.Scanner;

public class Main_9 {

    static int[] arr = {1,0,1,0,1,0};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr2 = new int[6];

        for (int i = 0; i < 6; i++) {
            int n = sc.nextInt();
            if(arr[i]==1) {
                arr2[i] = n;
            } else {
                arr2[i] = Integer.MAX_VALUE;
            }
        }

        int m = arr2[0];
        int idx = 0;

        for (int i = 0; i < 6; i++) {
            if(m > arr2[i]) {
                m = arr2[i];
                idx = i;
            }
        }

        System.out.println("arr[" + idx + "]=" + m);
    }
}

// 1.이해 00:22
// 2.설계 01:00
// 3.구현 06:53
// 4.테스트 07:00