package com.main.first.level18;

import java.util.Arrays;
import java.util.Scanner;

public class Main_8 {

    static int [] train = {3, 7, 6, 4, 2, 9, 1, 7};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[3];
        for (int i = 0; i < 3; i++) {
            arr[i] = sc.nextInt();
        }

        int start = 0;
        int end = 0;

        for (int i = 0; i < train.length; i++) {
            if(arr[0] == train[i]) {
                start = i;
            } else if (arr[2] == train[i]) {
                end = i;
            } else {
                continue;
            }

            if(start != 0 && end != 0) {
                break;
            }
        }

        System.out.println(start + "번~" + end + "번 칸");

    }
}

// 1.이해 00:14
// 2.설계 01:07
// 3.구현 09:50
// 4.테스트 010:17