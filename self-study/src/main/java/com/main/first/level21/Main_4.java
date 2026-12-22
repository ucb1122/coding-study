package com.main.first.level21;

import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        int n = sc.nextInt();
        recursion(0, n);
    }
    
    public static void recursion(int level, int n) {

        System.out.print(level);

        if(level == n) {
            return;
        }

        for (int i = 0; i < 2; i++) {
            recursion(level + 1, n);
        }
    }
}

// 1.이해 00:10
// 2.설계 00:15
// 3.구현 02:30
// 4.테스트 02:45