package com.main.first.level22_5;

import java.util.Scanner;

public class Main_2 {
    static char[] arr = {'x','o'};

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = sc.nextInt();
        char[] path = new char[n];

        run(0, path);
    }
    public static void run(int lev, char[] path) {
        if(lev == path.length) {
            System.out.println(new String (path, 0, lev));
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            path[lev] = arr[i];
            run(lev + 1, path);
            path[lev] = 0;
        }
    }
}

// 1.이해 00:30
// 2.설계 01:22
// 3.구현 03:49
// 4.테스트 04:20