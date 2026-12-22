package com.main.first.level22_5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String[] arr = new String[4];
        for (int i = 0; i < 4; i++) {
            String str = sc.next();
            arr[i] = str;
        }

        Arrays.sort(arr, Comparator.comparingInt(String::length));
        for(String s : arr) {
            System.out.println(s);
        }
    }
}

// 1.이해 00:26
// 2.설계 00:50
// 3.구현 03:11
// 4.테스트 03:30