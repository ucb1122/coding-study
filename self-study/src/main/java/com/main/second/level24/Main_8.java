package com.main.second.level24;

import java.util.Scanner;

public class Main_8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        int n = sc.nextInt();
        int n2 = sc.nextInt() + 1;
        int n3 = sc.nextInt();

        for (int i = 0; i < n3; i++) {
            System.out.print(str.substring(n, n2));
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00