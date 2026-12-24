package com.main.second.level24;

import java.util.Scanner;

public class Main_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        for(int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i));
        }

        System.out.println();
        for(int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00