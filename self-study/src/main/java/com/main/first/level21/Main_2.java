package com.main.first.level21;

import java.util.Scanner;

public class Main_2 {

    static String[] arr = {"qlqlaqkq", "tkaruqtkf"};
    static String[] arr2 = new String[2];

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        for (int i = 0; i < 2; i++) {
            arr2[i] = sc.next();
        }

        System.out.println((arr[1].equals(arr2[1]) && arr2[0].equals(arr2[0]))? "LOGIN": "INVAILD");
    }
}

// 1.이해 00:16
// 2.설계 00:20
// 3.구현 03:19
// 4.테스트 04:12