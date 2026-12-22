package com.main.first.level18_5;

import java.util.Scanner;

public class Main_5 {

    static String str = "ATKPTCABC";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char first = sc.next().charAt(0); // 왼출
        char second = sc.next().charAt(0); // 오출

        int fidx = 0;
        int sidx = 0;

        for (int i = 0; i < str.length(); i++) {
            if(first == str.charAt(i)) {
                fidx = i;
                break;
            }
        }

        for (int i = str.length() - 1; i > 0; i--) {
            if(second == str.charAt(i)) {
                sidx = i;
                break;
            }
        }
        if (fidx != -1 && sidx != -1) {
            System.out.println(Math.abs(sidx - fidx));
        }
    }
}

// 1.이해 00:44
// 2.설계 01:40
// 3.구현 06:49
// 4.테스트 07:00