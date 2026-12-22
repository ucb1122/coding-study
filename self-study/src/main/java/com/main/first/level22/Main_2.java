package com.main.first.level22;

import java.util.Scanner;

public class Main_2 {

    static Scanner sc = new Scanner(System.in);
    static int count = 0;
    static String[] strArr = new String[3];

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            strArr[i] = sc.next();
        }

        run(0);

        if (count == 3) {
            System.out.println("WOW");
        } else if (count >= 1) {
            System.out.println("GOOD");
        } else {
            System.out.println("BAD");
        }
    }

    public static void run(int lev) {
        if (lev == 1) {
            return;
        }

        if (strArr[0].equals(strArr[1])) count++;
        if (strArr[1].equals(strArr[2])) count++;
        if (strArr[0].equals(strArr[2])) count++;

        run(lev + 1);
    }
}

// 1.이해 00:17
// 2.설계 00:45
// 3.구현 10:32
// 4.테스트 18:41