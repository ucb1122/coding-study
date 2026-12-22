package com.main.first.level22;

import java.util.Arrays;
import java.util.Scanner;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);
    static String[] arr = new String[4];
    public static void main(String[] args) {
        for (int i = 0; i < 4; i++) {
            arr[i] = sc.next();
        }
        int mini = 0;
        int maxi = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].length() < arr[mini].length()) {
                mini = i;
            }
            if (arr[i].length() > arr[maxi].length()) {
                maxi = i;
            }
        }

        System.out.println("긴문장:" + maxi);
        System.out.println("짧은문장:" + mini);
    }
}

// 1.이해 01:00
// 2.설계 03:00
// 3.구현 07:00
// 4.테스트 08:00