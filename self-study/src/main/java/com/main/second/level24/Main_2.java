package com.main.second.level24;

import java.util.Scanner;

public class Main_2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String str2 = sc.next();

            if(str2.contains(str)) {
                System.out.println("O");
            } else {
                System.out.println("X");
            }
        }
    }
}

// 1.이해 00:56
// 2.설계 01:10
// 3.구현 03:50
// 4.테스트 05:14