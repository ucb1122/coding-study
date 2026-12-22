package com.main.first.level21;

import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = sc.nextInt();
        recursion(0, n);

    }
    
    public static void recursion(int level, int n ) {
        if(level == 2 ) {
            return;
        }

        for (int i = 0; i < n; i++) {
            recursion(level + 1, n);
        }
    }
}

// 1.이해 00:19
// 2.설계 00:20
// 3.구현 01:42
// 4.테스트 01:59