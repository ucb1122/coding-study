package com.main.first.level21;

import java.util.Arrays;
import java.util.Scanner;

public class Main_5 {

    static Scanner sc = new Scanner(System.in);

    static String[] arr = new String[3];
    static int max = 0;
    static String firstOne;
    static String maxOne;

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            String str = sc.next();
            if(str.length() > max) {
                maxOne = str;
                max = str.length();
            }
            arr[i] = str;
        }

        firstOne = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if(arr[i].equals(firstOne)) {
                System.out.println(maxOne);
                continue;
            }

            if(arr[i].equals(maxOne)){
                System.out.println(firstOne);
                continue;
        }
            System.out.println(arr[i]);
        }
    }
}

// 1.이해 00:15
// 2.설계 00:30
// 3.구현 01:29
// 4.테스트 02:14