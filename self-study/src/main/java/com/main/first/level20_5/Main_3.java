package com.main.first.level20_5;

import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        String str = sc.next();
        int len = str.length();

        String s1 = str.substring(0, len/2);
        String s2 = str.substring(len/2, len);

        System.out.println(s1.equals(s2)?"동일한문장":"다른문장");
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00