package com.main.first.level22;

import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);
    static char[] arr = {'B','G','T','K'};
    static char[] path = new char[5];
    public static void main(String[] args) {
        int goal = sc.nextInt();
        run(0, goal);
    }

    public static void run(int lev, int goal) {
        if(lev == goal) {
            System.out.println(new String(path, 0, lev));
            return;
        }

        for (int i = 0; i < 4; i++) {
            path[lev] = arr[i];
            run(lev + 1, goal);
            path[lev] = 0;
        }
    }
}

// 1.이해 01:05
// 2.설계 01:24
// 3.구현 05:50
// 4.테스트 06:10