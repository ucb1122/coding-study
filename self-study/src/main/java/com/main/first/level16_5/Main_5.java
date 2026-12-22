package com.main.first.level16_5;

import java.util.Scanner;

public class Main_5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        char c1 = sc.nextLine().charAt(0);
        char c2 = sc.nextLine().charAt(0);

        String answer = str.replace(c1, c2);
        System.out.println(answer);
    }
}

// 1.이해 00:10
// 2.설계 01:16
// 3.구현 02:31
// 4.테스트 03:15